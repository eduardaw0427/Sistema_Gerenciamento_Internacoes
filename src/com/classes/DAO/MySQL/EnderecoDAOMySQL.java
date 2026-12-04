package com.classes.DAO.MySQL;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import com.classes.Conexao.ConexaoBanco;
import com.classes.DTO.Endereco;

public class EnderecoDAOMySQL extends GenericDAOMySQL<Endereco> {
	public EnderecoDAOMySQL() {
        setNomeDaTabela("ENDERECO");
    }

    @Override
    public boolean inserir(Endereco e) {
        try {
            Connection conn = ConexaoBanco.conectar();
            String sql = "INSERT INTO " + getNomeDaTabela() + " (rua, numero, complemento, bairro, cidade, uf, cep) VALUES (?, ?, ?, ?, ?, ?, ?);";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, e.getRua());
            ps.setString(2, e.getNumero());
            ps.setString(3, e.getComplemento());
            ps.setString(4, e.getBairro());
            ps.setString(5, e.getCidade());
            ps.setString(6, e.getUf());
            ps.setString(7, e.getCep());
            ps.executeUpdate();
            ps.close();
            conn.close();
            return true;
        } catch (Exception ex) {
            ex.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean alterar(Endereco e) {
        try {
            Connection conn = ConexaoBanco.conectar();
            String sql = "UPDATE " + getNomeDaTabela() + " SET rua = ?, numero = ?, complemento = ?, bairro = ?, cidade = ?, uf = ?, cep = ? WHERE id_endereco = ?;";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, e.getRua());
            ps.setString(2, e.getNumero());
            ps.setString(3, e.getComplemento());
            ps.setString(4, e.getBairro());
            ps.setString(5, e.getCidade());
            ps.setString(6, e.getUf());
            ps.setString(7, e.getCep());
            ps.setInt(8, e.getIdEndereco());
            ps.executeUpdate();
            ps.close();
            conn.close();
            return true;
        } catch (Exception ex) {
            ex.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean excluir(Endereco e) {
        try {
            Connection conn = ConexaoBanco.conectar();
            String sql = "DELETE FROM " + getNomeDaTabela() + " WHERE id_endereco = ?;";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, e.getIdEndereco());
            ps.executeUpdate();
            ps.close();
            conn.close();
            return true;
        } catch (Exception ex) {
            ex.printStackTrace();
            return false;
        }
    }

    @Override
    public Endereco procurarPorCodigo(Endereco e) {
        try {
            Connection conn = ConexaoBanco.conectar();
            String sql = "SELECT * FROM " + getNomeDaTabela() + " WHERE id_endereco = ?;";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, e.getIdEndereco());
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Endereco obj = new Endereco(rs.getInt("id_endereco"), rs.getString("rua"), rs.getString("numero"),
                        rs.getString("complemento"), rs.getString("bairro"), rs.getString("cidade"),
                        rs.getString("uf"), rs.getString("cep"));
                ps.close(); rs.close(); conn.close();
                return obj;
            }
            ps.close(); rs.close(); conn.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;
    }

    @Override
    public Endereco procurarPorDescricao(Endereco e) {
        try {
            Connection conn = ConexaoBanco.conectar();
            String sql = "SELECT * FROM " + getNomeDaTabela() + " WHERE cep = ? AND numero = ?;";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, e.getCep());
            ps.setString(2, e.getNumero());
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Endereco obj = new Endereco(rs.getInt("id_endereco"), rs.getString("rua"), rs.getString("numero"),
                        rs.getString("complemento"), rs.getString("bairro"), rs.getString("cidade"),
                        rs.getString("uf"), rs.getString("cep"));
                ps.close(); rs.close(); conn.close();
                return obj;
            }
            ps.close(); rs.close(); conn.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;
    }

    @Override
    public boolean existe(Endereco e) {
        return procurarPorDescricao(e) != null;
    }

    @Override
    public List<Endereco> pesquisarTodos() {
        List<Endereco> lista = new ArrayList<>();
        try {
            Connection conn = ConexaoBanco.conectar();
            String sql = "SELECT * FROM " + getNomeDaTabela() + ";";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                lista.add(new Endereco(rs.getInt("id_endereco"), rs.getString("rua"), rs.getString("numero"),
                        rs.getString("complemento"), rs.getString("bairro"), rs.getString("cidade"),
                        rs.getString("uf"), rs.getString("cep")));
            }
            ps.close(); rs.close(); conn.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return lista;
    }
}
