package br.edu.fatecpg.CadastroFornecedoresApi.model;

import com.google.gson.annotations.SerializedName;

public class Socio {
    @SerializedName("nome_socio")
    private String nomeSocio;
    @SerializedName("cnpj_cpf_do_socio")
    private String cnpjSocio;
    @SerializedName("qualificacao_socio")
    private String qualificacaoSocio;

    public Socio(String nomeSocio, String cnpjSocio, String qualificacaoSocio) {
        this.nomeSocio = nomeSocio;
        this.cnpjSocio = cnpjSocio;
        this.qualificacaoSocio = qualificacaoSocio;
    }

    public String getNomeSocio() {
        return nomeSocio;
    }

    public void setNomeSocio(String nomeSocio) {
        this.nomeSocio = nomeSocio;
    }

    public String getCnpjSocio() {
        return cnpjSocio;
    }

    public void setCnpjSocio(String cnpjSocio) {
        this.cnpjSocio = cnpjSocio;
    }

    public String getQualificacaoSocio() {
        return qualificacaoSocio;
    }

    public void setQualificacaoSocio(String qualificacaoSocio) {
        this.qualificacaoSocio = qualificacaoSocio;
    }

    @Override
    public String toString() {
        return "Socio{" +
                "nomeSocio='" + nomeSocio + '\'' +
                ", cnpjSocio='" + cnpjSocio + '\'' +
                ", qualificacaoSocio='" + qualificacaoSocio + '\'' +
                '}';
    }
}
