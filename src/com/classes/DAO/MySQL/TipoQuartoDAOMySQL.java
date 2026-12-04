package com.classes.DAO.MySQL;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import com.classes.Conexao.ConexaoBanco;
import com.classes.DTO.TipoQuarto;

public class TipoQuartoDAOMySQL extends GenericDAOMySQL<TipoQuarto> {

    public TipoQuartoDAOMySQL() {
        setNomeDaTabela("TIPO_QUARTO");
    }

    @Override
    public boolean inserir(TipoQuarto t) {
        try {
            Connection conn = ConexaoBanco.conectar();
            String sql = "INSERT INTO " + getNomeDaTabela() + " (descricao, capacidade_maxima) VALUES (?, ?);";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, t.getDescricao());
            ps.setInt(2, t.getCapacidadeMaxima());
            ps.executeUpdate();
            ps.close(); conn.close();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean alterar(TipoQuarto t) {
        try {
            Connection conn = ConexaoBanco.conectar();
            String sql = "UPDATE " + getNomeDaTabela() + " SET descricao = ?, capacidade_maxima = ? WHERE id_tipo_quarto = ?;";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, t.getDescricao());
            ps.setInt(2, t.getCapacidadeMaxima());
            ps.setInt(3, t.getIdTipoQuarto());
            ps.executeUpdate();
            ps.close(); conn.close();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean excluir(TipoQuarto t) {
        try {
            Connection conn = ConexaoBanco.conectar();
            String sql = "DELETE FROM " + getNomeDaTabela() + " WHERE id_tipo_quarto = ?;";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, t.getIdTipoQuarto());
            ps.executeUpdate();
            ps.close(); conn.close();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public TipoQuarto procurarPorCodigo(TipoQuarto t) {
        try {
            Connection conn = ConexaoBanco.conectar();
            String sql = "SELECT * FROM " + getNomeDaTabela() + " WHERE id_tipo_quarto = ?;";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, t.getIdTipoQuarto());
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                TipoQuarto obj = new TipoQuarto(rs.getInt("id_tipo_quarto"), rs.getString("descricao"), rs.getInt("capacidade_maxima"));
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
    public TipoQuarto procurarPorDescricao(TipoQuarto t) {
        try {
            Connection conn = ConexaoBanco.conectar();
            String sql = "SELECT * FROM " + getNomeDaTabela() + " WHERE descricao = ?;";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, t.getDescricao());
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                TipoQuarto obj = new TipoQuarto(rs.getInt("id_tipo_quarto"), rs.getString("descricao"), rs.getInt("capacidade_maxima"));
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
    public boolean existe(TipoQuarto t) {
        return procurarPorDescricao(t) != null;
    }

    @Override
    public List<TipoQuarto> pesquisarTodos() {
        List<TipoQuarto> lista = new ArrayList<>();
        try {
            Connection conn = ConexaoBanco.conectar();
            String sql = "SELECT * FROM " + getNomeDaTabela() + ";";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                lista.add(new TipoQuarto(rs.getInt("id_tipo_quarto"), rs.getString("descricao"), rs.getInt("capacidade_maxima")));
            }
            ps.close(); rs.close(); conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }
}
