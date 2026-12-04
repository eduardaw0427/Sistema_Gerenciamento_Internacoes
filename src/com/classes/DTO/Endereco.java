package com.classes.DTO;

public class Endereco {
	 private int idEndereco;
	    private String rua;
	    private String numero;
	    private String complemento;
	    private String bairro;
	    private String cidade;
	    private String uf;
	    private String cep;

	    public Endereco() {}

	    public Endereco(int idEndereco) {
	        this.idEndereco = idEndereco;
	    }

	    public Endereco(String rua, String numero, String complemento, String bairro, String cidade, String uf, String cep) {
	        this.rua = rua;
	        this.numero = numero;
	        this.complemento = complemento;
	        this.bairro = bairro;
	        this.cidade = cidade;
	        this.uf = uf;
	        this.cep = cep;
	    }

	    public Endereco(int idEndereco, String rua, String numero, String complemento, String bairro, String cidade, String uf, String cep) {
	        this(rua, numero, complemento, bairro, cidade, uf, cep);
	        this.idEndereco = idEndereco;
	    }

	    public int getIdEndereco() { return idEndereco; }
	    public void setIdEndereco(int idEndereco) { this.idEndereco = idEndereco; }
	    public String getRua() { return rua; }
	    public void setRua(String rua) { this.rua = rua; }
	    public String getNumero() { return numero; }
	    public void setNumero(String numero) { this.numero = numero; }
	    public String getComplemento() { return complemento; }
	    public void setComplemento(String complemento) { this.complemento = complemento; }
	    public String getBairro() { return bairro; }
	    public void setBairro(String bairro) { this.bairro = bairro; }
	    public String getCidade() { return cidade; }
	    public void setCidade(String cidade) { this.cidade = cidade; }
	    public String getUf() { return uf; }
	    public void setUf(String uf) { this.uf = uf; }
	    public String getCep() { return cep; }
	    public void setCep(String cep) { this.cep = cep; }
	    
	    @Override
	    public String toString() {
	        StringBuilder builder = new StringBuilder();
	        builder.append("Endereco [idEndereco=");
	        builder.append(idEndereco);
	        builder.append(", rua=");
	        builder.append(rua);
	        builder.append(", numero=");
	        builder.append(numero);
	        builder.append(", complemento=");
	        builder.append(complemento);
	        builder.append(", bairro=");
	        builder.append(bairro);
	        builder.append(", cidade=");
	        builder.append(cidade);
	        builder.append(", uf=");
	        builder.append(uf);
	        builder.append(", cep=");
	        builder.append(cep);
	        builder.append("]");
	        return builder.toString();
	    }
}
