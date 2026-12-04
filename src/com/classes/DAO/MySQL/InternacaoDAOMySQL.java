package com.classes.DAO.MySQL;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import com.classes.Conexao.ConexaoBanco;
import com.classes.DTO.Internacao;
import com.classes.DTO.Leito;
import com.classes.DTO.Medico;
import com.classes.DTO.Paciente;
import com.ENUM.CaraterInternacao;
import com.ENUM.FormaCusteio;

public class InternacaoDAOMySQL extends GenericDAOMySQL<Internacao> {

	public InternacaoDAOMySQL() {
		setNomeDaTabela("INTERNACAO");
	}

	@Override
	public boolean inserir(Internacao i) {
		try {
			Connection conn = ConexaoBanco.conectar();
			String sql = "INSERT INTO " + getNomeDaTabela()
					+ " (motivoInternacao, dataEntrada, dataAlta, carater_internacao, forma_custeio, id_paciente, id_leito, id_medico) VALUES (?, ?, ?, ?, ?, ?, ?, ?);";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setString(1, i.getMotivoInternacao());
			ps.setTimestamp(2, new Timestamp(i.getDataEntrada().getTime()));
			if (i.getDataAlta() != null) {
				ps.setTimestamp(3, new Timestamp(i.getDataAlta().getTime()));
			} else {
				ps.setNull(3, java.sql.Types.TIMESTAMP);
			}
			ps.setString(4, i.getCaraterInternacao().name());
			ps.setString(5, i.getFormaCusteio().name());
			ps.setInt(6, i.getPaciente().getIdPaciente());
			ps.setInt(7, i.getLeito().getIdLeito());
			ps.setInt(8, i.getMedico().getIdMedico());
			ps.executeUpdate();
			ps.close();
			conn.close();
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public boolean alterar(Internacao i) {
		try {
			Connection conn = ConexaoBanco.conectar();
			String sql = "UPDATE " + getNomeDaTabela()
					+ " SET motivoInternacao = ?, dataEntrada = ?, dataAlta = ?, carater_internacao = ?, forma_custeio = ?, id_paciente = ?, id_leito = ?, id_medico = ? WHERE id_internacao = ?;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setString(1, i.getMotivoInternacao());
			ps.setTimestamp(2, new Timestamp(i.getDataEntrada().getTime()));
			if (i.getDataAlta() != null) {
				ps.setTimestamp(3, new Timestamp(i.getDataAlta().getTime()));
			} else {
				ps.setNull(3, java.sql.Types.TIMESTAMP);
			}
			ps.setString(4, i.getCaraterInternacao().name());
			ps.setString(5, i.getFormaCusteio().name());
			ps.setInt(6, i.getPaciente().getIdPaciente());
			ps.setInt(7, i.getLeito().getIdLeito());
			ps.setInt(8, i.getMedico().getIdMedico());
			ps.setInt(9, i.getIdInternacao());
			ps.executeUpdate();
			ps.close();
			conn.close();
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public boolean excluir(Internacao i) {
		try {
			Connection conn = ConexaoBanco.conectar();
			String sql = "DELETE FROM " + getNomeDaTabela() + " WHERE id_internacao = ?;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, i.getIdInternacao());
			ps.executeUpdate();
			ps.close();
			conn.close();
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public Internacao procurarPorCodigo(Internacao i) {
		try {
			Connection conn = ConexaoBanco.conectar();
			String sql = "SELECT * FROM " + getNomeDaTabela() + " WHERE id_internacao = ?;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, i.getIdInternacao());
			ResultSet rs = ps.executeQuery();
			if (rs.next()) {
				Internacao obj = montarInternacao(rs);
				ps.close();
				rs.close();
				conn.close();
				return obj;
			}
			ps.close();
			rs.close();
			conn.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public Internacao procurarPorDescricao(Internacao i) {
		try {
			Connection conn = ConexaoBanco.conectar();
			String sql = "SELECT * FROM " + getNomeDaTabela() + " WHERE motivoInternacao LIKE ?;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setString(1, "%" + i.getMotivoInternacao() + "%");
			ResultSet rs = ps.executeQuery();
			if (rs.next()) {
				Internacao obj = montarInternacao(rs);
				ps.close();
				rs.close();
				conn.close();
				return obj;
			}
			ps.close();
			rs.close();
			conn.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public boolean existe(Internacao i) {
		try {
			Connection conn = ConexaoBanco.conectar();
			String sql = "SELECT * FROM " + getNomeDaTabela() + " WHERE id_paciente = ? AND dataAlta IS NULL;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, i.getPaciente().getIdPaciente());
			ResultSet rs = ps.executeQuery();
			boolean achou = rs.next();
			ps.close();
			rs.close();
			conn.close();
			return achou;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public List<Internacao> pesquisarTodos() {
		List<Internacao> lista = new ArrayList<>();
		try {
			Connection conn = ConexaoBanco.conectar();
			String sql = "SELECT * FROM " + getNomeDaTabela() + ";";
			PreparedStatement ps = conn.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				lista.add(montarInternacao(rs));
			}
			ps.close();
			rs.close();
			conn.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return lista;
	}

	public boolean registrarAlta(int idInternacao, Date dataAlta) {
		try {
			Connection conn = ConexaoBanco.conectar();
			String sql = "UPDATE " + getNomeDaTabela() + " SET dataAlta = ? WHERE id_internacao = ?;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setTimestamp(1, new Timestamp(dataAlta.getTime()));
			ps.setInt(2, idInternacao);
			ps.executeUpdate();
			ps.close();
			conn.close();
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public List<Internacao> listarInternacoesAtivas() {
		List<Internacao> lista = new ArrayList<>();
		try {
			Connection conn = ConexaoBanco.conectar();
			String sql = "SELECT * FROM " + getNomeDaTabela() + " WHERE dataAlta IS NULL;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				lista.add(montarInternacao(rs));
			}
			ps.close();
			rs.close();
			conn.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return lista;
	}

	public List<Internacao> historicoPorPaciente(int idPaciente) {
		List<Internacao> lista = new ArrayList<>();
		try {
			Connection conn = ConexaoBanco.conectar();
			String sql = "SELECT * FROM " + getNomeDaTabela() + " WHERE id_paciente = ? ORDER BY dataEntrada DESC;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, idPaciente);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				lista.add(montarInternacao(rs));
			}
			ps.close();
			rs.close();
			conn.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return lista;
	}

	public List<Internacao> pesquisarPorPeriodo(Date inicio, Date fim) {
		List<Internacao> lista = new ArrayList<>();
		try {
			Connection conn = ConexaoBanco.conectar();
			String sql = "SELECT * FROM " + getNomeDaTabela() + " WHERE dataEntrada BETWEEN ? AND ?;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setTimestamp(1, new Timestamp(inicio.getTime()));
			ps.setTimestamp(2, new Timestamp(fim.getTime()));
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				lista.add(montarInternacao(rs));
			}
			ps.close();
			rs.close();
			conn.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return lista;
	}

	public List<String> relatorioInternacoesPorSetor() {
		List<String> relatorio = new ArrayList<>();
		try {
			Connection conn = ConexaoBanco.conectar();
			String sql = "SELECT s.nome AS setor, COUNT(i.id_internacao) AS total " + "FROM INTERNACAO i "
					+ "JOIN LEITO l ON i.id_leito = l.id_leito " + "JOIN QUARTO q ON l.id_quarto = q.id_quarto "
					+ "JOIN SETOR s ON q.id_setor = s.id_setor " + "GROUP BY s.nome ORDER BY total DESC;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				relatorio.add(rs.getString("setor") + ": " + rs.getInt("total") + " internações");
			}
			ps.close();
			rs.close();
			conn.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return relatorio;
	}

	public double calcularTempoMedioPermanencia() {
		double media = 0;
		try {
			Connection conn = ConexaoBanco.conectar();
			String sql = "SELECT AVG(DATEDIFF(dataAlta, dataEntrada)) AS media_dias FROM INTERNACAO WHERE dataAlta IS NOT NULL;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();
			if (rs.next()) {
				media = rs.getDouble("media_dias");
			}
			ps.close();
			rs.close();
			conn.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return media;
	}

	private Internacao montarInternacao(ResultSet rs) throws Exception {
		Timestamp tsEntrada = rs.getTimestamp("dataEntrada");
		Timestamp tsAlta = rs.getTimestamp("dataAlta");
		Date dtEntrada = tsEntrada != null ? new Date(tsEntrada.getTime()) : null;
		Date dtAlta = tsAlta != null ? new Date(tsAlta.getTime()) : null;
		CaraterInternacao caraterEnum = CaraterInternacao.valueOf(rs.getString("carater_internacao").toUpperCase());
		FormaCusteio custeioEnum = FormaCusteio.valueOf(rs.getString("forma_custeio").toUpperCase());
		return new Internacao(rs.getInt("id_internacao"), rs.getString("motivoInternacao"), dtEntrada, dtAlta,
				caraterEnum, custeioEnum, new Paciente(rs.getInt("id_paciente")), new Leito(rs.getInt("id_leito")),
				new Medico(rs.getInt("id_medico")));
	}

}
