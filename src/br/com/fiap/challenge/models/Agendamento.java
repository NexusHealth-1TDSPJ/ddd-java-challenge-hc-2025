package br.com.fiap.challenge.models;

import java.util.Date;

public class Agendamento {
    private Date dataConsulta;
    private String nomePaci;
    private String nomeMedic;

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

    public String getNomeMedic() {
        return nomeMedic;
    }

    public void setNomeMedic(String nomeMedic) {
        this.nomeMedic = nomeMedic;
    }
}
