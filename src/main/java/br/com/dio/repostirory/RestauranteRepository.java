package br.com.dio.repostirory;

import br.com.dio.conn.Conexao;
import br.com.dio.domain.Restaurante;
import br.com.dio.domain.enums.Categoria;
import com.mysql.cj.protocol.Resultset;
import lombok.Getter;
import lombok.extern.log4j.Log4j2;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;


@Log4j2
public class RestauranteRepository {

    /*
    table restaurante
    create table restaurante(
	restaurante_id int primary key auto_increment,
    restaurante_name varchar(50) not null,
    restaurante_desc varchar(150) not null,
    restaurante_categoria varchar(20) not null
);

     */

    public void save(Restaurante restaurante) {
        String sql = "INSERT INTO systemFood.restaurante (restaurante_name, restaurante_desc, restaurante_categoria) VALUES (?, ?, ?)";

        try (Connection conn = Conexao.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, restaurante.getNome());
            ps.setString(2, restaurante.getDescricao());
            ps.setString(3, restaurante.getCategoria().name());
            int rowsAffected = ps.executeUpdate();
            log.info("Restaurante '{}' Saved successful, Rows Affected '{}'", restaurante.getNome(), rowsAffected);
        } catch (SQLException e) {
            log.error("Error While Save Restaurante on DataBase", e);
        }
    }

    public void update(Restaurante restaurante) {
        String sql = "UPDATE systemFood.restaurante SET restaurante_name = ?, restaurante_desc = ?, restaurante_categoria = ? WHERE restaurante_id = ?";

        try (Connection conn = Conexao.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, restaurante.getNome());
            ps.setString(2, restaurante.getDescricao());
            ps.setString(3, restaurante.getCategoria().name());
            ps.setInt(4, restaurante.getId());
            int rowsAffected = ps.executeUpdate();
            log.info("Restaurante '{}' Updated successful, Rows Affected '{}'", restaurante.getNome(), rowsAffected);
        } catch (SQLException e) {
            log.error("Error While Update Restaurante on DataBase", e);
        }
    }

    public void delete(int id) {
        String sql = "DELETE FROM systemFood.restaurante WHERE restaurante_id = ?";

        try (Connection conn = Conexao.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            int rowsAffected = ps.executeUpdate();
            log.info("Restaurante by Id '{}' Deleted successful, Rows Affected '{}'", id, rowsAffected);
        } catch (SQLException e) {
            log.error("Error While Delete Restaurante on DataBase", e);
        }

    }

    public List<Restaurante> findAll() {
        String sql = "SELECT * FROM systemFood.restaurante";
        List<Restaurante> restaurantes = new ArrayList<>();
        try (Connection conn = Conexao.getConexao();
            PreparedStatement ps = conn.prepareStatement(sql)){
            ResultSet rs = ps.executeQuery();
            while (rs.next()){
                Restaurante r = Restaurante.builder()
                        .id(rs.getInt("restaurante_id"))
                        .nome(rs.getString("restaurante_name"))
                        .descricao(rs.getString("restaurante_desc"))
                        .categoria(Categoria.valueOf(rs.getString("restaurante_categoria")))
                        .build();
                restaurantes.add(r);
            }

        }catch (SQLException e){
            log.error("Erros While Finding All Restaurante", e);
        }
        return restaurantes;
    }

    public List<Restaurante> findByName(String name) {
        String sql = "SELECT * FROM systemFood.restaurante WHERE restaurante_name LIKE ?";
        List<Restaurante> restaurantes = new ArrayList<>();
        try (Connection conn = Conexao.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1,"%"+name+"%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()){
                Restaurante r = Restaurante.builder()
                        .id(rs.getInt("restaurante_id"))
                        .nome(rs.getString("restaurante_name"))
                        .descricao(rs.getString("restaurante_desc"))
                        .categoria(Categoria.valueOf(rs.getString("restaurante_categoria")))
                        .build();
                restaurantes.add(r);
            }

        }catch (SQLException e){
            log.error("Erros While Finding Restaurante", e);
        }
        return restaurantes;
    }
}
