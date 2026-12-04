package com.classes.DTO;

public class Medico {
	 	private int idMedico;
	    private String nome;
	    private String especialidade;

	    public Medico() {}

	    public Medico(int idMedico) {
	        this.idMedico = idMedico;
	    }

	    public Medico(String nome, String especialidade) {
	        this.nome = nome;
	        this.especialidade = especialidade;
	    }

	    public Medico(int idMedico, String nome, String especialidade) {
	        this.idMedico = idMedico;
	        this.nome = nome;
	        this.especialidade = especialidade;
	    }

	    public int getIdMedico() { return idMedico; }
	    public void setIdMedico(int idMedico) { this.idMedico = idMedico; }
	    public String getNome() { return nome; }
	    public void setNome(String nome) { this.nome = nome; }
	    public String getEspecialidade() { return especialidade; }
	    public void setEspecialidade(String especialidade) { this.especialidade = especialidade; }

	    @Override
	    public String toString() {
	        StringBuilder builder = new StringBuilder();
	        builder.append("Medico [idMedico=");
	        builder.append(idMedico);
	        builder.append(", nome=");
	        builder.append(nome);
	        builder.append(", especialidade=");
	        builder.append(especialidade);
	        builder.append("]");
	        return builder.toString();
	    }
}
