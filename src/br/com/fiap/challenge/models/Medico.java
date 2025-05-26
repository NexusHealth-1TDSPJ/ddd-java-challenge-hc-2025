package br.com.fiap.challenge.models;

import br.com.fiap.challenge.enums.AreaAtuacao;

public class Medico extends Usuario {
    private String crm;
    private AreaAtuacao areaAtuacao;

    @Override
    public String exibirUsuario() {
        return "Médico: " + nome + ", CRM: " + crm + ", Área: " + areaAtuacao;
}

    public void setAreaAtuacao(AreaAtuacao areaAtuacao) {
        this.areaAtuacao = areaAtuacao;
    }

    public void setCrm(String crm) {
        this.crm = crm;
    }
}
