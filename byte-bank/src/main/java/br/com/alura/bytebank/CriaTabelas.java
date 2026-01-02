package br.com.alura.bytebank;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class CriaTabelas {

    public static void main(String[] args) {

        // Agora conectamos direto no banco /bytebank
        String url = "jdbc:mysql://localhost:3306/bytebank";
        String usuario = "root";
        String senha = "root";

        try {
            Connection connection = DriverManager.getConnection(url, usuario, senha);

            // Criação do objeto Statement para mandar comandos SQL
            Statement stm = connection.createStatement();

            // Comando SQL puro
            String s = " ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;";
            String sql = "CREATE TABLE conta (" +
                                      "numero int NOT NULL," +
                                      "saldo decimal(10.0) DEFAULT NULL," +
                                      "cliente_nome varchar(50) DEFAULT NULL," +
                                      "cliente_cpf varchar(11) DEFAULT NULL," +
                                      "cliente_email varchar(50) DEFAULT NULL," +
                                      "PRIMARY KEY (numero))";

            stm.execute(sql);

            System.out.println("Tabela 'conta' criada com sucesso!");
            connection.close();

        } catch (SQLException e) {
            System.out.println("Erro ao criar tabela: " + e.getMessage());
            e.printStackTrace();
        }
    }
}