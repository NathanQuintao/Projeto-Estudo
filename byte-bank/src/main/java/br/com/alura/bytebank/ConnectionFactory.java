package br.com.alura.bytebank;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class ConnectionFactory {

    public Connection recuperarConexao() {

        try {
            // --- LINHA MÁGICA: Força o carregamento do Driver ---
            Class.forName("com.mysql.cj.jdbc.Driver");

            // --- PASSO 1: Conectar ao MySQL (Geral) para criar o banco ---
            Connection conexaoServidor = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/?useTimeZone=true&serverTimezone=UTC",
                    "root",
                    "root"
            );

            Statement stm = conexaoServidor.createStatement();
            stm.execute("CREATE DATABASE IF NOT EXISTS bytebank");
            conexaoServidor.close();

            // --- PASSO 2: Conectar ao banco específico 'bytebank' ---
            return DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/bytebank?useTimeZone=true&serverTimezone=UTC",
                    "root",
                    "root"
            );

        } catch (SQLException | ClassNotFoundException e) {
            // Adicionei o ClassNotFoundException no catch
            System.out.println("Ocorreu um erro: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }
}