package com.classes.DAO.MySQL;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import com.classes.Conexao.ConexaoBanco;
import com.classes.DTO.Endereco;
import com.classes.DTO.Paciente;
import com.classes.util.DataUtil;

public class PacienteDAOMySQL extends GenericDAOMySQL<Paciente> {

    public PacienteDAOMySQL() {
        setNomeDaTabela("PACIENTE");
    }

    @Override
    public boolean inserir(Paciente p) {
        try {
            Connection conn = ConexaoBanco.conectar();
            String sql = "INSERT INTO " + getNomeDaTabela() + " (nome, sobrenome, cpf, telefone, dataNascimento, id_endereco) VALUES (?, ?, ?, ?, ?, ?);";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, p.getNome());
            ps.setString(2, p.getSobrenome());
            ps.setString(3, p.getCpf());
            ps.setString(4, p.getTelefone());
            ps.setString(5, DataUtil.DataForStringMySQL(p.getDataNascimento()));
            ps.setInt(6, p.getEndereco().getIdEndereco());
            ps.executeUpdate();
            ps.close(); conn.close();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean alterar(Paciente p) {
        try {
            Connection conn = ConexaoBanco.conectar();
            String sql = "UPDATE " + getNomeDaTabela() + " SET nome = ?, sobrenome = ?, cpf = ?, telefone = ?, dataNascimento = ?, id_endereco = ? WHERE id_paciente = ?;";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, p.getNome());
            ps.setString(2, p.getSobrenome());
            ps.setString(3, p.getCpf());
            ps.setString(4, p.getTelefone());
            ps.setString(5, DataUtil.DataForStringMySQL(p.getDataNascimento()));
            ps.setInt(6, p.getEndereco().getIdEndereco());
            ps.setInt(7, p.getIdPaciente());
            ps.executeUpdate();
            ps.close(); conn.close();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean excluir(Paciente p) {
        try {
            Connection conn = ConexaoBanco.conectar();
            String sql = "DELETE FROM " + getNomeDaTabela() + " WHERE id_paciente = ?;";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, p.getIdPaciente());
            ps.executeUpdate();
            ps.close(); conn.close();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public Paciente procurarPorCodigo(Paciente p) {
        try {
            Connection conn = ConexaoBanco.conectar();
            String sql = "SELECT * FROM " + getNomeDaTabela() + " WHERE id_paciente = ?;";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, p.getIdPaciente());
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Paciente obj = registrarPaciente(rs);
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
    public Paciente procurarPorDescricao(Paciente p) {
        try {
            Connection conn = ConexaoBanco.conectar();
            String sql = "SELECT * FROM " + getNomeDaTabela() + " WHERE cpf = ?;";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, p.getCpf());
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Paciente obj = registrarPaciente(rs);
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
    public boolean existe(Paciente p) {
        return procurarPorDescricao(p) != null;
    }

    @Override
    public List<Paciente> pesquisarTodos() {
        List<Paciente> lista = new ArrayList<>();
        try {
            Connection conn = ConexaoBanco.conectar();
            String sql = "SELECT * FROM " + getNomeDaTabela() + ";";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                lista.add(registrarPaciente(rs));
            }
            ps.close(); rs.close(); conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }

    private Paciente registrarPaciente(ResultSet rs) throws Exception {
        Endereco end = new Endereco(rs.getInt("id_endereco"));
        return new Paciente(rs.getInt("id_paciente"), rs.getString("nome"), rs.getString("sobrenome"),
                rs.getString("cpf"), rs.getString("telefone"), rs.getDate("dataNascimento"), end);
    }
}
