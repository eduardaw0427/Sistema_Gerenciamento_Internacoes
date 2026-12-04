package com.classes.DAO.MySQL;

import com.interfaces.IPersistencia;

public abstract class GenericDAOMySQL<T> implements IPersistencia<T>{

    private String nomeDaTabela = "";

    public String getNomeDaTabela() {
		return nomeDaTabela;
	}
	public void setNomeDaTabela(String nomeDaTabela) {
		this.nomeDaTabela = nomeDaTabela;
	}

}