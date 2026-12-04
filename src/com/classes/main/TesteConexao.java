package com.classes.main;

import java.sql.Connection;
import com.classes.Conexao.ConexaoBanco;

public class TesteConexao {

	public static void main(String[] args) {
Connection conn = ConexaoBanco.conectar();
        
        if (conn != null) {
            System.out.println("SUCESSO! Conectado ao banco de dados!");
        } else {
            System.out.println("FALHA! Não foi possível conectar.");
        }

	}

}
