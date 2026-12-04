package com.classes.DAO.MySQL;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import com.classes.Conexao.ConexaoBanco;
import com.classes.DTO.Quarto;
import com.classes.DTO.Setor;
import com.classes.DTO.TipoQuarto;

public class QuartoDAOMySQL extends GenericDAOMySQL<Quarto> {

    public QuartoDAOMySQL() {
        setNomeDaTabela("QUARTO");
    }

    @Override
    public boolean inserir(Quarto q) {
        try {
            Connection conn = ConexaoBanco.conectar();
            String sql = "INSERT INTO " + getNomeDaTabela() + " (numeroQuarto, id_setor, id_tipo_quarto) VALUES (?, ?, ?);";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, q.getNumeroQuarto());
            ps.setInt(2, q.getSetor().getIdSetor());
            ps.setInt(3, q.getTipoQuarto().getIdTipoQuarto());
            ps.executeUpdate();
            ps.close(); conn.close();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean alterar(Quarto q) {
        try {
            Connection conn = ConexaoBanco.conectar();
            String sql = "UPDATE " + getNomeDaTabela() + " SET numeroQuarto = ?, id_setor = ?, id_tipo_quarto = ? WHERE id_quarto = ?;";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, q.getNumeroQuarto());
            ps.setInt(2, q.getSetor().getIdSetor());
            ps.setInt(3, q.getTipoQuarto().getIdTipoQuarto());
            ps.setInt(4, q.getIdQuarto());
            ps.executeUpdate();
            ps.close(); conn.close();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean excluir(Quarto q) {
        try {
            Connection conn = ConexaoBanco.conectar();
            String sql = "DELETE FROM " + getNomeDaTabela() + " WHERE id_quarto = ?;";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, q.getIdQuarto());
            ps.executeUpdate();
            ps.close(); conn.close();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public Quarto procurarPorCodigo(Quarto q) {
        try {
            Connection conn = ConexaoBanco.conectar();
            String sql = "SELECT * FROM " + getNomeDaTabela() + " WHERE id_quarto = ?;";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, q.getIdQuarto());
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Quarto obj = new Quarto(rs.getInt("id_quarto"), rs.getString("numeroQuarto"),
                        new Setor(rs.getInt("id_setor")), new TipoQuarto(rs.getInt("id_tipo_quarto")));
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
    public Quarto procurarPorDescricao(Quarto q) {
        try {
            Connection conn = ConexaoBanco.conectar();
            String sql = "SELECT * FROM " + getNomeDaTabela() + " WHERE numeroQuarto = ?;";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, q.getNumeroQuarto());
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Quarto obj = new Quarto(rs.getInt("id_quarto"), rs.getString("numeroQuarto"),
                        new Setor(rs.getInt("id_setor")), new TipoQuarto(rs.getInt("id_tipo_quarto")));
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
    public boolean existe(Quarto q) {
        return procurarPorDescricao(q) != null;
    }

    @Override
    public List<Quarto> pesquisarTodos() {
        List<Quarto> lista = new ArrayList<>();
        try {
            Connection conn = ConexaoBanco.conectar();
            String sql = "SELECT * FROM " + getNomeDaTabela() + ";";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                lista.add(new Quarto(rs.getInt("id_quarto"), rs.getString("numeroQuarto"),
                        new Setor(rs.getInt("id_setor")), new TipoQuarto(rs.getInt("id_tipo_quarto"))));
            }
            ps.close(); rs.close(); conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }
}
