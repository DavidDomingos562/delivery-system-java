package br.com.dio.repostirory;

import br.com.dio.conn.Conexao;
import br.com.dio.domain.*;
import br.com.dio.domain.enums.StatusPedido;
import lombok.extern.log4j.Log4j2;

import javax.swing.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Log4j2
public class PedidoRepository {

    public void save(Pedido pedido) {

        try (Connection conn = Conexao.getConexao()) {
            conn.setAutoCommit(false);

            try {
                insertPedido(conn, pedido);
                insertItem(conn, pedido);
                conn.commit();
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        } catch (SQLException e) {
            log.error("Error while save Pedido on database ", e);
        }
    }

    private void insertPedido(Connection conn, Pedido pedido) throws SQLException {
        String sql = """
                INSERT INTO pedido(user_id, restaurante_id, pedido_data, valor_total, pedido_status)
                VALUES(?, ?, ?, ?, ?)
                """;
        try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, pedido.getUsuario().getId());
            ps.setInt(2, pedido.getRestaurante().getId());
            ps.setTimestamp(3, Timestamp.valueOf(pedido.getDateTime()));
            ps.setBigDecimal(4, pedido.calcularPedido());
            ps.setString(5, pedido.getStatus().name());
            int rowsAffect = ps.executeUpdate();
            log.info("Pedido Insert on database, Rows Affected '{}'", rowsAffect);

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (!rs.next()) {
                    throw new SQLException("Id Not Generated");
                }
                pedido.setId(rs.getInt(1));
            }

        }

    }

    private void insertItem(Connection conn, Pedido pedido) throws SQLException {
        String sql = """
                    INSERT INTO systemFood.item_pedido(pedido_id, comida_id,quantidade,preco_unitario)
                    VALUES (?,?,?,?)
                """;

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            for (ItemPedido item : pedido.getItemPedido()) {
                ps.setInt(1, pedido.getId());
                ps.setInt(2, item.getComida().getId());
                ps.setInt(3, item.getQuantidade());
                ps.setBigDecimal(4, item.getPrecoUnitario());
                ps.addBatch();
            }
            ps.executeBatch();
        }
    }

    public boolean updateStatus(Pedido pedido) {
        String sql = """
                UPDATE systemFood.pedido SET pedido_status = ?
                WHERE pedido_id = ? AND restaurante_id = ?
                """;

        try (Connection conn = Conexao.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, pedido.getStatus().name());
            ps.setInt(2, pedido.getId());
            ps.setInt(3, pedido.getRestaurante().getId());
            int rowsAffected = ps.executeUpdate();
            log.info("Status updated to '{}' successful, Rows Affected '{}'", pedido.getStatus(), rowsAffected);
            return rowsAffected > 0;

        } catch (SQLException e) {
            log.error("Error while updating status of pedido '{}'", pedido.getId(), e);
            return false;
        }

    }

    public void delete(int id) {
        String sql = "DELETE FROM systemFood.pedido WHERE pedido_id = ?";

        try (Connection conn = Conexao.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            int rowsAffected = ps.executeUpdate();
            log.info("Pedido by Id '{}' Deleted successful, Rows Affected '{}'", id, rowsAffected);
        } catch (SQLException e) {
            log.error("Error While Delete Pedido on DataBase", e);
        }

    }

    public List<Pedido> findAll() {
        return buscarPedido(null);
    }

    public List<Pedido> findRestaurante(Integer idRestaurante) {
        return buscarPedido(idRestaurante);
    }

    private List<Pedido> buscarPedido(Integer restauranteId) {
        String sql = """
                SELECT
                    p.pedido_id,
                    p.pedido_data,
                    p.valor_total,
                    p.pedido_status,
                    u.user_id,
                    u.user_name,
                    r.restaurante_id,
                    r.restaurante_name
                FROM systemFood.pedido p
                    INNER JOIN systemFood.users u ON p.user_id = u.user_id
                    INNER JOIN systemFood.restaurante r ON p.restaurante_id = r.restaurante_id
                """;
        if (restauranteId != null) {
            sql += " WHERE p.restaurante_id = ?";
        }

        List<Pedido> items = new ArrayList<>();

        try (Connection conn = Conexao.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            if (restauranteId != null) {
                ps.setInt(1, restauranteId);
            }
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                int idPedido = rs.getInt("pedido_id");

                Usuario u = Usuario.builder()
                        .id(rs.getInt("user_id"))
                        .nome(rs.getString("user_name"))
                        .build();

                Restaurante r = Restaurante.builder()
                        .id(rs.getInt("restaurante_id"))
                        .nome(rs.getString("restaurante_name"))
                        .build();

                Pedido p = Pedido.builder()
                        .id(idPedido)
                        .usuario(u)
                        .restaurante(r)
                        .itemPedido(findByItems(conn, idPedido))
                        .dateTime(rs.getTimestamp("pedido_data").toLocalDateTime())
                        .preco(rs.getBigDecimal("valor_total"))
                        .status(StatusPedido.valueOf(rs.getString("pedido_status")))
                        .build();

                items.add(p);
            }
        } catch (SQLException e) {
            log.error("Error while finding pedidos", e);
        }
        return items;

    }

    private List<ItemPedido> findByItems(Connection conn, int idPedido) throws SQLException {
        String sql = """
                SELECT i.quantidade, i.preco_unitario, c.comida_id, c.comida_name
                FROM systemFood.item_pedido i
                    INNER JOIN systemFood.comida c ON i.comida_id = c.comida_id
                WHERE i.pedido_id = ?
                """;
        List<ItemPedido> itens = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idPedido);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Comida c = Comida.builder()
                        .id(rs.getInt("comida_id"))
                        .nome(rs.getString("comida_name"))
                        .build();

                ItemPedido it = ItemPedido.builder()
                        .comida(c)
                        .precoUnitario(rs.getBigDecimal("preco_unitario"))
                        .quantidade(rs.getInt("quantidade"))
                        .build();
                itens.add(it);
            }

        }
        return itens;
    }
}
