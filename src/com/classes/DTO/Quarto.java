package com.classes.DTO;

public class Quarto {
    private int idQuarto;
    private String numeroQuarto;
    private Setor setor;
    private TipoQuarto tipoQuarto;

    public Quarto() {
        this.setor = new Setor();
        this.tipoQuarto = new TipoQuarto();
    }

    public Quarto(int idQuarto) {
        this();
        this.idQuarto = idQuarto;
    }

    public Quarto(String numeroQuarto, Setor setor, TipoQuarto tipoQuarto) {
        this.numeroQuarto = numeroQuarto;
        this.setor = setor;
        this.tipoQuarto = tipoQuarto;
    }

    public Quarto(int idQuarto, String numeroQuarto, Setor setor, TipoQuarto tipoQuarto) {
        this(numeroQuarto, setor, tipoQuarto);
        this.idQuarto = idQuarto;
    }

    public int getIdQuarto() { return idQuarto; }
    public void setIdQuarto(int idQuarto) { this.idQuarto = idQuarto; }
    public String getNumeroQuarto() { return numeroQuarto; }
    public void setNumeroQuarto(String numeroQuarto) { this.numeroQuarto = numeroQuarto; }
    public Setor getSetor() { return setor; }
    public void setSetor(Setor setor) { this.setor = setor; }
    public TipoQuarto getTipoQuarto() { return tipoQuarto; }
    public void setTipoQuarto(TipoQuarto tipoQuarto) { this.tipoQuarto = tipoQuarto; }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("Quarto [idQuarto=");
        builder.append(idQuarto);
        builder.append(", numeroQuarto=");
        builder.append(numeroQuarto);
        builder.append(", setor=");
        builder.append(setor != null ? setor.getIdSetor() : 0);
        builder.append(", tipoQuarto=");
        builder.append(tipoQuarto != null ? tipoQuarto.getIdTipoQuarto() : 0);
        builder.append("]");
        return builder.toString();
    }
}
