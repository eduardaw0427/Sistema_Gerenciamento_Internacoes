package com.classes.BO;

import java.util.Date;
import java.util.List;
import com.classes.DAO.MySQL.InternacaoDAOMySQL;
import com.classes.DTO.Internacao;
import com.interfaces.IPersistencia;

public class InternacaoBO extends GenericBO<Internacao> {
	private InternacaoDAOMySQL dao;
	
	public InternacaoBO(IPersistencia<Internacao> p) {
        super(p);
        this.dao = (InternacaoDAOMySQL) p;
    } 
    public boolean registrarAlta(int idInternacao, Date dataAlta) {
        return dao.registrarAlta(idInternacao, dataAlta);
    }

    public List<Internacao> listarInternacoesAtivas() {
        return dao.listarInternacoesAtivas();
    }

    public List<Internacao> historicoPorPaciente(int idPaciente) {
        return dao.historicoPorPaciente(idPaciente);
    }

    public List<Internacao> pesquisarPorPeriodo(Date inicio, Date fim) {
        return dao.pesquisarPorPeriodo(inicio, fim);
    }

    public List<String> relatorioInternacoesPorSetor() {
        return dao.relatorioInternacoesPorSetor();
    }

    public double calcularTempoMedioPermanencia() {
        return dao.calcularTempoMedioPermanencia();
    }

}
