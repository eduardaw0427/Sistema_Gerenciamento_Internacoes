package com.classes.DTO;

import java.util.Date;
import com.ENUM.CaraterInternacao;
import com.ENUM.FormaCusteio;

public class Internacao {
    private int idInternacao;
    private String motivoInternacao;
    private Date dataEntrada;
    private Date dataAlta;
    private CaraterInternacao caraterInternacao;
    private FormaCusteio formaCusteio;
    private Paciente paciente;
    private Leito leito;
    private Medico medico;

    public Internacao() {
        this.paciente = new Paciente();
        this.leito = new Leito();
        this.medico = new Medico();
    }

    public Internacao(int idInternacao) {
        this();
        this.idInternacao = idInternacao;
    }

    public Internacao(String motivoInternacao, Date dataEntrada, Date dataAlta, CaraterInternacao caraterInternacao, FormaCusteio formaCusteio, Paciente paciente, Leito leito, Medico medico) {
        this.motivoInternacao = motivoInternacao;
        this.dataEntrada = dataEntrada;
        this.dataAlta = dataAlta;
        this.caraterInternacao = caraterInternacao;
        this.formaCusteio = formaCusteio;
        this.paciente = paciente;
        this.leito = leito;
        this.medico = medico;
    }

    public Internacao(int idInternacao, String motivoInternacao, Date dataEntrada, Date dataAlta, CaraterInternacao caraterInternacao, FormaCusteio formaCusteio, Paciente paciente, Leito leito, Medico medico) {
        this(motivoInternacao, dataEntrada, dataAlta, caraterInternacao, formaCusteio, paciente, leito, medico);
        this.idInternacao = idInternacao;
    }

    public int getIdInternacao() { return idInternacao; }
    public void setIdInternacao(int idInternacao) { this.idInternacao = idInternacao; }
    public String getMotivoInternacao() { return motivoInternacao; }
    public void setMotivoInternacao(String motivoInternacao) { this.motivoInternacao = motivoInternacao; }
    public Date getDataEntrada() { return dataEntrada; }
    public void setDataEntrada(Date dataEntrada) { this.dataEntrada = dataEntrada; }
    public Date getDataAlta() { return dataAlta; }
    public void setDataAlta(Date dataAlta) { this.dataAlta = dataAlta; }
    public CaraterInternacao getCaraterInternacao() { return caraterInternacao; }
    public void setCaraterInternacao(CaraterInternacao caraterInternacao) { this.caraterInternacao = caraterInternacao; }
    public FormaCusteio getFormaCusteio() { return formaCusteio; }
    public void setFormaCusteio(FormaCusteio formaCusteio) { this.formaCusteio = formaCusteio; }
    public Paciente getPaciente() { return paciente; }
    public void setPaciente(Paciente paciente) { this.paciente = paciente; }
    public Leito getLeito() { return leito; }
    public void setLeito(Leito leito) { this.leito = leito; }
    public Medico getMedico() { return medico; }
    public void setMedico(Medico medico) { this.medico = medico; }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("Internacao [idInternacao=");
        builder.append(idInternacao);
        builder.append(", motivoInternacao=");
        builder.append(motivoInternacao);
        builder.append(", dataEntrada=");
        builder.append(dataEntrada);
        builder.append(", dataAlta=");
        builder.append(dataAlta);
        builder.append(", caraterInternacao=");
        builder.append(caraterInternacao);
        builder.append(", formaCusteio=");
        builder.append(formaCusteio);
        builder.append(", paciente=");
        builder.append(paciente != null ? paciente.getIdPaciente() : 0);
        builder.append(", leito=");
        builder.append(leito != null ? leito.getIdLeito() : 0);
        builder.append(", medico=");
        builder.append(medico != null ? medico.getIdMedico() : 0);
        builder.append("]");
        return builder.toString();
    }
}
