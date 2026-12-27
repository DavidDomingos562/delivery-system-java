package br.com.dio.conn;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {
        public static Connection getConexao() throws SQLException {
            return DriverManager.getConnection("jdbc:mysql://localhost:3308/anime_store", "root", "dvd123");
        }

}
