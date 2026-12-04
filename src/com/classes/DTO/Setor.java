package com.classes.DTO;

public class Setor {
    private int idSetor;
    private String nome;

    public Setor() {}

    public Setor(int idSetor) {
        this.idSetor = idSetor;
    }

    public Setor(String nome) {
        this.nome = nome;
    }

    public Setor(int idSetor, String nome) {
        this.idSetor = idSetor;
        this.nome = nome;
    }

    public int getIdSetor() { return idSetor; }
    public void setIdSetor(int idSetor) { this.idSetor = idSetor; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    
    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("Setor [idSetor=");
        builder.append(idSetor);
        builder.append(", nome=");
        builder.append(nome);
        builder.append("]");
        return builder.toString();
    }
}
