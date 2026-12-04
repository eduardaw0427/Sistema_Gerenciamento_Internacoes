package com.classes.Conexao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoBanco {

    // Certifique-se de que o banco no MySQL tenha exatamente este nome
    final static String NOME_DO_BANCO = "sistema_internacao";
    final static String USUARIO = "root";
    final static String SENHA = "senha2007";

    public static Connection conectar() {
        try {
            // Driver atualizado para MySQL 8+ (se usar MySQL 5, mantenha sem o ".cj")
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // URL com parâmetros recomendados para evitar erros de timezone e SSL
            String url = "jdbc:mysql://localhost:3306/" + NOME_DO_BANCO + "?useTimezone=true&serverTimezone=UTC&useSSL=false";
            
            return DriverManager.getConnection(url, USUARIO, SENHA);
            
        } catch (ClassNotFoundException e) {
            System.err.println("Erro: Driver JDBC do MySQL não encontrado no projeto.");
            e.printStackTrace();
            return null;
        } catch (SQLException e) {
            System.err.println("Erro ao conectar ao banco de dados: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
}
