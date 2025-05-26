package br.com.fiap.challenge.models;

import java.util.Date;

public class Relatorio {

    private String resumoConsulta;

    private String nomePaci;

    private Date dataConsulta;

    public String getResumoConsulta() {
        return resumoConsulta;
    }

    public void setResumoConsulta(String resumoConsulta) {
        this.resumoConsulta = resumoConsulta;
    }

    public Date getDataConsulta() {
        return dataConsulta;
    }

    public void setDataConsulta(Date dataConsulta) {
        this.dataConsulta = dataConsulta;
    }

    public String getNomePaci() {
        return nomePaci;
    }

    public void setNomePaci(String nomePaci) {
        this.nomePaci = nomePaci;
    }
}
