package com.classes.DTO;

public class Leito {
    private int idLeito;
    private String numeroLeito;
    private Quarto quarto;

    public Leito() {
        this.quarto = new Quarto();
    }

    public Leito(int idLeito) {
        this();
        this.idLeito = idLeito;
    }

    public Leito(String numeroLeito, Quarto quarto) {
        this.numeroLeito = numeroLeito;
        this.quarto = quarto;
    }

    public Leito(int idLeito, String numeroLeito, Quarto quarto) {
        this(numeroLeito, quarto);
        this.idLeito = idLeito;
    }

    public int getIdLeito() { return idLeito; }
    public void setIdLeito(int idLeito) { this.idLeito = idLeito; }
    public String getNumeroLeito() { return numeroLeito; }
    public void setNumeroLeito(String numeroLeito) { this.numeroLeito = numeroLeito; }
    public Quarto getQuarto() { return quarto; }
    public void setQuarto(Quarto quarto) { this.quarto = quarto; }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("Leito [idLeito=");
        builder.append(idLeito);
        builder.append(", numeroLeito=");
        builder.append(numeroLeito);
        builder.append(", quarto=");
        builder.append(quarto != null ? quarto.getIdQuarto() : 0);
        builder.append("]");
        return builder.toString();
    }
}
