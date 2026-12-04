package com.classes.DAO.MySQL;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import com.classes.Conexao.ConexaoBanco;
import com.classes.DTO.Setor;

public class SetorDAOMySQL extends GenericDAOMySQL<Setor> {

    public SetorDAOMySQL() {
        setNomeDaTabela("SETOR");
    }

    @Override
    public boolean inserir(Setor s) {
        try {
            Connection conn = ConexaoBanco.conectar();
            String sql = "INSERT INTO " + getNomeDaTabela() + " (nome) VALUES (?);";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, s.getNome());
            ps.executeUpdate();
            ps.close(); conn.close();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean alterar(Setor s) {
        try {
            Connection conn = ConexaoBanco.conectar();
            String sql = "UPDATE " + getNomeDaTabela() + " SET nome = ? WHERE id_setor = ?;";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, s.getNome());
            ps.setInt(2, s.getIdSetor());
            ps.executeUpdate();
            ps.close(); conn.close();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean excluir(Setor s) {
        try {
            Connection conn = ConexaoBanco.conectar();
            String sql = "DELETE FROM " + getNomeDaTabela() + " WHERE id_setor = ?;";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, s.getIdSetor());
            ps.executeUpdate();
            ps.close(); conn.close();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public Setor procurarPorCodigo(Setor s) {
        try {
            Connection conn = ConexaoBanco.conectar();
            String sql = "SELECT * FROM " + getNomeDaTabela() + " WHERE id_setor = ?;";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, s.getIdSetor());
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Setor obj = new Setor(rs.getInt("id_setor"), rs.getString("nome"));
                ps.close(); rs.close(); conn.close();
                return obj;
            }
            ps.close(); rs.close(); conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public Setor procurarPorDescricao(Setor s) {
        try {
            Connection conn = ConexaoBanco.conectar();
            String sql = "SELECT * FROM " + getNomeDaTabela() + " WHERE nome = ?;";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, s.getNome());
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Setor obj = new Setor(rs.getInt("id_setor"), rs.getString("nome"));
                ps.close(); rs.close(); conn.close();
                return obj;
            }
            ps.close(); rs.close(); conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public boolean existe(Setor s) {
        return procurarPorDescricao(s) != null;
    }

    @Override
    public List<Setor> pesquisarTodos() {
        List<Setor> lista = new ArrayList<>();
        try {
            Connection conn = ConexaoBanco.conectar();
            String sql = "SELECT * FROM " + getNomeDaTabela() + ";";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                lista.add(new Setor(rs.getInt("id_setor"), rs.getString("nome")));
            }
            ps.close(); rs.close(); conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }
}
