package br.com.alura.bytebank;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class TesteConexao {

    public static void main(String[] args) {
        String usuario = "root";
        String senha = "root";

        try {
            // --- PASSO 1: Conectar ao MySQL (Geral) para criar o banco ---
            System.out.println("Conectando ao servidor MySQL...");
            // Note que a URL termina em 3306/, sem o nome do banco
            Connection conexaoServidor = DriverManager.getConnection("jdbc:mysql://localhost:3306/", usuario, senha);

            Statement stm = conexaoServidor.createStatement();
            // DICA: Use "IF NOT EXISTS" para não dar erro se você rodar o código 2 vezes
            stm.execute("CREATE DATABASE IF NOT EXISTS bytebank");

            System.out.println("Banco 'bytebank' criado (ou já existente).");
            conexaoServidor.close(); // Fecha a conexão com o servidor geral

            // --- PASSO 2: Conectar ao banco específico 'bytebank' ---
            System.out.println("Tentando conectar ao banco bytebank...");
            String urlBanco = "jdbc:mysql://localhost:3306/bytebank";

            Connection conexaoBanco = DriverManager.getConnection(urlBanco, usuario, senha);
            System.out.println("Conexão com o banco 'bytebank' estabelecida com sucesso!");

            conexaoBanco.close();

        } catch (SQLException e) {
            System.out.println("Ocorreu um erro: " + e.getMessage());
            e.printStackTrace();
        }
    }
}