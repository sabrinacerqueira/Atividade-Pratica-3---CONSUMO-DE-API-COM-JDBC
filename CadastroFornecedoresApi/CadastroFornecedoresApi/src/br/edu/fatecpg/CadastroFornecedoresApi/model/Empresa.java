package br.edu.fatecpg.CadastroFornecedoresApi.model;

import com.google.gson.annotations.SerializedName;

import java.util.ArrayList;
import java.util.List;

public class Empresa {
    private String cnpj;
    @SerializedName("razao_social")
    private String razaoSocial;
    @SerializedName("nome_fantasia")
    private String nomeFantasia;
    private String logradouro;
    private List<Socio> qsa = new ArrayList<>();

    public Empresa(String cnpj, String razaoSocial, String nomeFantasia, String logradouro, List<Socio> qsa) {
        this.cnpj = cnpj;
        this.razaoSocial = razaoSocial;
        this.nomeFantasia = nomeFantasia;
        this.logradouro = logradouro;
        this.qsa = qsa;
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public String getRazaoSocial() {
        return razaoSocial;
    }

    public void setRazaoSocial(String razao_social) {
        this.razaoSocial = razao_social;
    }

    public String getNomeFantasia() {
        return nomeFantasia;
    }

    public void setNomeFantasia(String nome_fantasia) {
        this.nomeFantasia = nome_fantasia;
    }

    public String getLogradouro() {
        return logradouro;
    }

    public void setLogradouro(String logradouro) {
        this.logradouro = logradouro;
    }

    public List<Socio> getQsa() {
        return qsa;
    }

    public void setQsa(List<Socio> qsa) {
        this.qsa = qsa;
    }

    @Override
    public String toString() {
        return "Empresa{" +
                "cnpj='" + cnpj + '\'' +
                ", razao_social='" + razaoSocial + '\'' +
                ", nome_fantasia='" + nomeFantasia + '\'' +
                ", logradouro='" + logradouro + '\'' +
                ", qsa=" + qsa +
                '}';
    }
}
