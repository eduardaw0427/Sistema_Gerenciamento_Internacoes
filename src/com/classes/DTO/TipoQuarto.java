package com.classes.DTO;

public class TipoQuarto {
    private int idTipoQuarto;
    private String descricao;
    private int capacidadeMaxima;

    public TipoQuarto() {}

    public TipoQuarto(int idTipoQuarto) {
        this.idTipoQuarto = idTipoQuarto;
    }

    public TipoQuarto(String descricao, int capacidadeMaxima) {
        this.descricao = descricao;
        this.capacidadeMaxima = capacidadeMaxima;
    }

    public TipoQuarto(int idTipoQuarto, String descricao, int capacidadeMaxima) {
        this.idTipoQuarto = idTipoQuarto;
        this.descricao = descricao;
        this.capacidadeMaxima = capacidadeMaxima;
    }

    public int getIdTipoQuarto() { return idTipoQuarto; }
    public void setIdTipoQuarto(int idTipoQuarto) { this.idTipoQuarto = idTipoQuarto; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public int getCapacidadeMaxima() { return capacidadeMaxima; }
    public void setCapacidadeMaxima(int capacidadeMaxima) { this.capacidadeMaxima = capacidadeMaxima; }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("TipoQuarto [idTipoQuarto=");
        builder.append(idTipoQuarto);
        builder.append(", descricao=");
        builder.append(descricao);
        builder.append(", capacidadeMaxima=");
        builder.append(capacidadeMaxima);
        builder.append("]");
        return builder.toString();
    }
}
