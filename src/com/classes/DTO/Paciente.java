package com.classes.DTO;

import java.util.Date;

public class Paciente {
    private int idPaciente;
    private String nome;
    private String sobrenome;
    private String cpf;
    private String telefone;
    private Date dataNascimento;
    private Endereco endereco;

    public Paciente() {
        this.endereco = new Endereco();
    }

    public Paciente(int idPaciente) {
        this();
        this.idPaciente = idPaciente;
    }

    public Paciente(String nome, String sobrenome, String cpf, String telefone, Date dataNascimento, Endereco endereco) {
        this.nome = nome;
        this.sobrenome = sobrenome;
        this.cpf = cpf;
        this.telefone = telefone;
        this.dataNascimento = dataNascimento;
        this.endereco = endereco;
    }

    public Paciente(int idPaciente, String nome, String sobrenome, String cpf, String telefone, Date dataNascimento, Endereco endereco) {
        this(nome, sobrenome, cpf, telefone, dataNascimento, endereco);
        this.idPaciente = idPaciente;
    }

    public int getIdPaciente() { return idPaciente; }
    public void setIdPaciente(int idPaciente) { this.idPaciente = idPaciente; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getSobrenome() { return sobrenome; }
    public void setSobrenome(String sobrenome) { this.sobrenome = sobrenome; }
    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }
    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }
    public Date getDataNascimento() { return dataNascimento; }
    public void setDataNascimento(Date dataNascimento) { this.dataNascimento = dataNascimento; }
    public Endereco getEndereco() { return endereco; }
    public void setEndereco(Endereco endereco) { this.endereco = endereco; }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("Paciente [idPaciente=");
        builder.append(idPaciente);
        builder.append(", nome=");
        builder.append(nome);
        builder.append(", sobrenome=");
        builder.append(sobrenome);
        builder.append(", cpf=");
        builder.append(cpf);
        builder.append(", telefone=");
        builder.append(telefone);
        builder.append(", dataNascimento=");
        builder.append(dataNascimento);
        builder.append(", endereco=");
        builder.append(endereco != null ? endereco.getIdEndereco() : 0);
        builder.append("]");
        return builder.toString();
    }
    
}
