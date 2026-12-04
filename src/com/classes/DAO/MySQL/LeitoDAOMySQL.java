package com.classes.DAO.MySQL;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import com.classes.Conexao.ConexaoBanco;
import com.classes.DTO.Leito;
import com.classes.DTO.Quarto;

public class LeitoDAOMySQL extends GenericDAOMySQL<Leito> {

    public LeitoDAOMySQL() {
        setNomeDaTabela("LEITO");
    }

    @Override
    public boolean inserir(Leito l) {
        try {
            Connection conn = ConexaoBanco.conectar();
            String sql = "INSERT INTO " + getNomeDaTabela() + " (numeroLeito, id_quarto) VALUES (?, ?);";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, l.getNumeroLeito());
            ps.setInt(2, l.getQuarto().getIdQuarto());
            ps.executeUpdate();
            ps.close(); conn.close();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean alterar(Leito l) {
        try {
            Connection conn = ConexaoBanco.conectar();
            String sql = "UPDATE " + getNomeDaTabela() + " SET numeroLeito = ?, id_quarto = ? WHERE id_leito = ?;";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, l.getNumeroLeito());
            ps.setInt(2, l.getQuarto().getIdQuarto());
            ps.setInt(3, l.getIdLeito());
            ps.executeUpdate();
            ps.close(); conn.close();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean excluir(Leito l) {
        try {
            Connection conn = ConexaoBanco.conectar();
            String sql = "DELETE FROM " + getNomeDaTabela() + " WHERE id_leito = ?;";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, l.getIdLeito());
            ps.executeUpdate();
            ps.close(); conn.close();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public Leito procurarPorCodigo(Leito l) {
        try {
            Connection conn = ConexaoBanco.conectar();
            String sql = "SELECT * FROM " + getNomeDaTabela() + " WHERE id_leito = ?;";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, l.getIdLeito());
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Leito obj = new Leito(rs.getInt("id_leito"), rs.getString("numeroLeito"), new Quarto(rs.getInt("id_quarto")));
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
    public Leito procurarPorDescricao(Leito l) {
        try {
            Connection conn = ConexaoBanco.conectar();
            String sql = "SELECT * FROM " + getNomeDaTabela() + " WHERE numeroLeito = ?;";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, l.getNumeroLeito());
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Leito obj = new Leito(rs.getInt("id_leito"), rs.getString("numeroLeito"), new Quarto(rs.getInt("id_quarto")));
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
    public boolean existe(Leito l) {
        return procurarPorDescricao(l) != null;
    }

    @Override
    public List<Leito> pesquisarTodos() {
        List<Leito> lista = new ArrayList<>();
        try {
            Connection conn = ConexaoBanco.conectar();
            String sql = "SELECT * FROM " + getNomeDaTabela() + ";";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                lista.add(new Leito(rs.getInt("id_leito"), rs.getString("numeroLeito"), new Quarto(rs.getInt("id_quarto"))));
            }
            ps.close(); rs.close(); conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }

    // MÉTODO ESPECÍFICO: Listar leitos disponíveis (não ocupados em internações ativas)
    public List<Leito> listarLeitosDisponiveis() {
        List<Leito> lista = new ArrayList<>();
        try {
            Connection conn = ConexaoBanco.conectar();
            String sql = "SELECT * FROM LEITO WHERE id_leito NOT IN (SELECT id_leito FROM INTERNACAO WHERE dataAlta IS NULL);";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                lista.add(new Leito(rs.getInt("id_leito"), rs.getString("numeroLeito"), new Quarto(rs.getInt("id_quarto"))));
            }
            ps.close(); rs.close(); conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }

    // MÉTODO ESPECÍFICO: Listar leitos ocupados no momento
    public List<Leito> listarLeitosOcupados() {
        List<Leito> lista = new ArrayList<>();
        try {
            Connection conn = ConexaoBanco.conectar();
            String sql = "SELECT * FROM LEITO WHERE id_leito IN (SELECT id_leito FROM INTERNACAO WHERE dataAlta IS NULL);";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                lista.add(new Leito(rs.getInt("id_leito"), rs.getString("numeroLeito"), new Quarto(rs.getInt("id_quarto"))));
            }
            ps.close(); rs.close(); conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }
}
