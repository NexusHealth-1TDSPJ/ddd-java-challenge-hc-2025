package br.com.fiap.challenge.models;

public class Paciente extends Usuario{
    private int idPaciente;
    private String acompanhanteNome;

    @Override
    public String exibirUsuario() {
        return "br.com.fiap.challenge.models.Paciente: " + nome + ", CPF: " + cpf;

}

    public int getIdPaciente() {
        return idPaciente;
    }

    public void setIdPaciente(int idPaciente) {
        this.idPaciente = idPaciente;
    }

    public String getAcompanhanteNome() {
        return acompanhanteNome;
    }

    public void setAcompanhanteNome(String acompanhanteNome) {
        this.acompanhanteNome = acompanhanteNome;
    }
}
