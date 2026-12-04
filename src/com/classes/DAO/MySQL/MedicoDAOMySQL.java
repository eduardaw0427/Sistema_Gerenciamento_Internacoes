package com.classes.DAO.MySQL;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import com.classes.Conexao.ConexaoBanco;
import com.classes.DTO.Medico;

public class MedicoDAOMySQL extends GenericDAOMySQL<Medico> {

    public MedicoDAOMySQL() {
        setNomeDaTabela("MEDICO");
    }

    @Override
    public boolean inserir(Medico m) {
        try {
            Connection conn = ConexaoBanco.conectar();
            String sql = "INSERT INTO " + getNomeDaTabela() + " (nome, especialidade) VALUES (?, ?);";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, m.getNome());
            ps.setString(2, m.getEspecialidade());
            ps.executeUpdate();
            ps.close(); conn.close();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean alterar(Medico m) {
        try {
            Connection conn = ConexaoBanco.conectar();
            String sql = "UPDATE " + getNomeDaTabela() + " SET nome = ?, especialidade = ? WHERE id_medico = ?;";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, m.getNome());
            ps.setString(2, m.getEspecialidade());
            ps.setInt(3, m.getIdMedico());
            ps.executeUpdate();
            ps.close(); conn.close();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean excluir(Medico m) {
        try {
            Connection conn = ConexaoBanco.conectar();
            String sql = "DELETE FROM " + getNomeDaTabela() + " WHERE id_medico = ?;";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, m.getIdMedico());
            ps.executeUpdate();
            ps.close(); conn.close();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public Medico procurarPorCodigo(Medico m) {
        try {
            Connection conn = ConexaoBanco.conectar();
            String sql = "SELECT * FROM " + getNomeDaTabela() + " WHERE id_medico = ?;";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, m.getIdMedico());
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Medico obj = new Medico(rs.getInt("id_medico"), rs.getString("nome"), rs.getString("especialidade"));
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
    public Medico procurarPorDescricao(Medico m) {
        try {
            Connection conn = ConexaoBanco.conectar();
            String sql = "SELECT * FROM " + getNomeDaTabela() + " WHERE nome = ?;";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, m.getNome());
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Medico obj = new Medico(rs.getInt("id_medico"), rs.getString("nome"), rs.getString("especialidade"));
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
    public boolean existe(Medico m) {
        return procurarPorDescricao(m) != null;
    }

    @Override
    public List<Medico> pesquisarTodos() {
        List<Medico> lista = new ArrayList<>();
        try {
            Connection conn = ConexaoBanco.conectar();
            String sql = "SELECT * FROM " + getNomeDaTabela() + ";";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                lista.add(new Medico(rs.getInt("id_medico"), rs.getString("nome"), rs.getString("especialidade")));
            }
            ps.close(); rs.close(); conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }
}
