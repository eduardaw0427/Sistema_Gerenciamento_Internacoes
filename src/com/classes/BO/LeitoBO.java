package com.classes.BO;

import java.util.List;
import com.classes.DAO.MySQL.LeitoDAOMySQL;
import com.classes.DTO.Leito;
import com.interfaces.IPersistencia;

public class LeitoBO extends GenericBO<Leito> {
	private LeitoDAOMySQL dao;
	
	public LeitoBO(IPersistencia<Leito> p) {
        super(p);
        this.dao = (LeitoDAOMySQL) p;
    } 

    public List<Leito> listarLeitosDisponiveis() {
        return dao.listarLeitosDisponiveis();
    }

    public List<Leito> listarLeitosOcupados() {
        return dao.listarLeitosOcupados();
    }

}
