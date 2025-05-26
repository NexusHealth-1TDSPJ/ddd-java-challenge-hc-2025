package br.com.fiap.challenge.models;

public class Consulta {
    private String senhaChamada;
    private String nomePaci;
    private String nomeMedic;

    public String getSenhaChamada() {
        return senhaChamada;
    }

    public void setSenhaChamada(String senhaChamada) {
        this.senhaChamada = senhaChamada;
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
