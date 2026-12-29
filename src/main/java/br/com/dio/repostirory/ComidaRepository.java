package br.com.dio.repostirory;

import br.com.dio.conn.Conexao;
import br.com.dio.domain.Comida;
import br.com.dio.domain.Restaurante;
import lombok.extern.log4j.Log4j2;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Log4j2
public class ComidaRepository {

    public void save(Comida comida) {
        String sql = "INSERT INTO systemFood.comida (comida_name, comida_desc, comida_preco, restaurante_id_comida) VALUES (?, ?, ?, ?)";

        try (Connection conn = Conexao.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, comida.getNome());
            ps.setString(2, comida.getDescricao());
            ps.setBigDecimal(3, comida.getPreco());
            ps.setInt(4, comida.getRestaurante().getId());
            int rowsAffected = ps.executeUpdate();
            log.info("Comida '{}' Saved successful, Rows Affected '{}'", comida.getNome(), rowsAffected);
        } catch (SQLException e) {
            log.error("Error While Save Comida on DataBase", e);
        }
    }

    public void update(Comida comida) {
        String sql = "UPDATE systemFood.comida SET comida_name = ?, comida_desc = ?, comida_preco = ? WHERE restaurante_id_comida = ?";

        try (Connection conn = Conexao.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, comida.getNome());
            ps.setString(2, comida.getDescricao());
            ps.setBigDecimal(3, comida.getPreco());
            ps.setInt(4, comida.getRestaurante().getId());
            int rowsAffected = ps.executeUpdate();
            log.info("Comida '{}' Updated successful, Rows Affected '{}'", comida.getNome(), rowsAffected);
        } catch (SQLException e) {
            log.error("Error While Update Comida on DataBase", e);
        }
    }

    public void delete(Integer id) {
        String sql = "DELETE FROM systemFood.comida WHERE comida_id = ?";

        try (Connection conn = Conexao.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            int rowsAffected = ps.executeUpdate();
            log.info("Comida by Id '{}' Deleted successful, Rows Affected '{}'", id, rowsAffected);
        } catch (SQLException e) {
            log.error("Error While Delete Comida on DataBase", e);
        }

    }

    public Optional<Comida> findById(Integer id) {
        String sql = "SELECT comida_id,comida_name,comida_preco FROM systemFood.comida WHERE comida_id = ?";

        try (Connection conn = Conexao.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return Optional.of(Comida.builder()
                        .id(rs.getInt("comida_id"))
                        .nome(rs.getString("comida_name"))
                        .preco(rs.getBigDecimal("comida_preco"))
                        .build());
            }

        } catch (SQLException e) {
            log.error("Error while finding comida by id", e);
        }
        return Optional.empty();
    }

    public List<Comida> findAll() {
        String sql = "SELECT c.comida_name, c.comida_preco, r.restaurante_name " +
                "FROM systemFood.comida c " +
                "INNER JOIN systemFood.restaurante r ON c.restaurante_id_comida = r.restaurante_id";
        List<Comida> comidas = new ArrayList<>();
        try (Connection conn = Conexao.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Restaurante r = Restaurante.builder()
                        .nome(rs.getString("restaurante_name"))
                        .build();

                Comida c = Comida.builder()
                        .nome(rs.getString("comida_name"))
                        .preco(rs.getBigDecimal("comida_preco"))
                        .restaurante(r)
                        .build();
                comidas.add(c);
            }

        } catch (SQLException e) {
            log.error("Erros While Finding All Comida", e);
        }
        return comidas;
    }

    public List<Comida> findByName(String name) {
        String sql = """
                SELECT c.comida_name, c.comida_preco, r.restaurante_name FROM systemFood.comida c
                INNER JOIN restaurante r ON c.restaurante_id_comida = r.restaurante_id                                                        
                WHERE comida_name LIKE ?
                """;
        List<Comida> restaurantes = new ArrayList<>();
        try (Connection conn = Conexao.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + name + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Restaurante r = Restaurante.builder()
                        .nome(rs.getString("restaurante_name"))
                        .build();

                Comida c = Comida.builder()
                        .nome(rs.getString("comida_name"))
                        .preco(rs.getBigDecimal("comida_preco"))
                        .restaurante(r)
                        .build();
                restaurantes.add(c);
            }

        } catch (SQLException e) {
            log.error("Erros While Finding Comida", e);
        }
        return restaurantes;
    }
}
