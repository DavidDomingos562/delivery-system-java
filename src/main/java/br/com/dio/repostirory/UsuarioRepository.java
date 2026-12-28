package br.com.dio.repostirory;

import br.com.dio.conn.Conexao;
import br.com.dio.domain.Usuario;
import lombok.extern.log4j.Log4j2;
import org.mindrot.jbcrypt.BCrypt;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import java.util.List;
import java.util.Optional;

@Log4j2
public class UsuarioRepository {

    public void save(Usuario usuario) {
        String sql = "INSERT INTO systemFood.users (user_name, user_email, user_password, user_number) VALUES (?, ?, ?, ?)";

        try (Connection conn = Conexao.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, usuario.getNome());
            ps.setString(2, usuario.getEmail());
            ps.setString(3, BCrypt.hashpw(usuario.getPassword(), BCrypt.gensalt()));
            ps.setString(4, usuario.getNumber());
            int rowsAffected = ps.executeUpdate();
            log.info("Usuario '{}' Saved successful, Rows Affected '{}'", usuario.getNome(), rowsAffected);
        } catch (SQLException e) {
            log.error("Error While Save Usuario on DataBase", e);
        }
    }

    public void update(Usuario usuario) {
        String sql = "UPDATE systemFood.users SET user_name = ?, user_email = ?, user_number = ? WHERE user_id = ?";

        try (Connection conn = Conexao.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, usuario.getNome());
            ps.setString(2, usuario.getEmail());
            ps.setString(3, usuario.getNumber());
            ps.setInt(4, usuario.getId());
            int rowsAffected = ps.executeUpdate();
            log.info("Usuario '{}' Updated successful, Rows Affected '{}'", usuario.getNome(), rowsAffected);
        } catch (SQLException e) {
            log.error("Error While Update Usuario on DataBase", e);
        }
    }

    public void updatePassword(Integer id, String newPassword){
        String sql = "UPDATE systemFood.users SET user_password = ?";

        try(Connection conn = Conexao.getConexao();
            PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, BCrypt.hashpw(newPassword, BCrypt.gensalt()));
            int rowsAffected = ps.executeUpdate();
            log.info("'User Password Update successful, Rows Affected '{}'", rowsAffected);

        }catch (SQLException e){
            log.error("Error While Update User Password", e);
        }
    }

    public void delete(int id) {
        String sql = "DELETE FROM systemFood.users WHERE user_id = ?";

        try (Connection conn = Conexao.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            int rowsAffected = ps.executeUpdate();
            log.info("Usuario by Id '{}' Deleted successful, Rows Affected '{}'", id, rowsAffected);
        } catch (SQLException e) {
            log.error("Error While Delete Usuario on DataBase", e);
        }

    }

    public List<Usuario> findAll() {
        String sql = "SELECT * FROM systemFood.users";
        List<Usuario> users = new ArrayList<>();
        try (Connection conn = Conexao.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql)){
            ResultSet rs = ps.executeQuery();
            while (rs.next()){
                Usuario u = Usuario.builder()
                        .id(rs.getInt("user_id"))
                        .nome(rs.getString("user_name"))
                        .email(rs.getString("user_email"))
                        .password(rs.getString("user_password"))
                        .number(rs.getString("user_number"))
                        .build();
                users.add(u);
            }

        }catch (SQLException e){
            log.error("Erros While Finding All Usuario", e);
        }
        return users;
    }

    public Optional<Usuario> findByEmail(String email) {
        String sql = "SELECT * FROM systemFood.users WHERE user_email = ?";
        try (Connection conn = Conexao.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1,email);
            ResultSet rs = ps.executeQuery();
            while (rs.next()){
                return Optional.of( Usuario.builder()
                        .id(rs.getInt("user_id"))
                        .nome(rs.getString("user_name"))
                        .email(rs.getString("user_email"))
                        .password(rs.getString("user_password"))
                        .number(rs.getString("user_number"))
                        .build());
            }

        }catch (SQLException e){
            log.error("Erros While Finding By Email", e);
        }
        return Optional.empty();
    }

    public void login(String email, String password){

    }

}
