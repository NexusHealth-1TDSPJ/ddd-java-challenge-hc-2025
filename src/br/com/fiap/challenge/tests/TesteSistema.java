package br.com.fiap.challenge.tests;

import br.com.fiap.challenge.enums.AreaAtuacao;
import br.com.fiap.challenge.models.Agendamento;
import br.com.fiap.challenge.models.Consulta;
import br.com.fiap.challenge.models.Dependente;
import br.com.fiap.challenge.models.Medico;
import br.com.fiap.challenge.models.Paciente;
import java.util.Date;

public class TesteSistema {

    public static void main(String[] args) {
        Medico medico = new Medico();
        medico.setNome("Dr. João");
        medico.setIdade(45);
        medico.setCpf("123.456.789-00");
        medico.setCrm("CRM12345");
        medico.setAreaAtuacao(AreaAtuacao.FISIOTERAPIA);

        Paciente paciente = new Paciente();
        paciente.setNome("Maria Silva");
        paciente.setIdade(30);
        paciente.setCpf("987.654.321-00");
        paciente.setIdPaciente(1);
        paciente.setAcompanhanteNome("José Silva");

        Consulta consulta = new Consulta();
        consulta.setSenhaChamada("ABC123");
        consulta.setNomePaci(paciente.getNome());

        Agendamento agendamento = new Agendamento();
        agendamento.setDataConsulta(new Date());
        agendamento.setNomePaci(paciente.getNome());
        agendamento.setNomeMedic(medico.getNome());

        Dependente dependente = new Dependente();
        dependente.setNomeDepend("Pedro Silva");
        dependente.setIdPaciente(paciente.getIdPaciente());

        System.out.println(medico.exibirUsuario());
        System.out.println(paciente.exibirUsuario());
        System.out.println("Consulta - Senha: " + consulta.getSenhaChamada() + ", Paciente: " + consulta.getNomePaci() + ", Médico: " + consulta.getNomeMedic());
        System.out.println("Agendamento - Data: " + agendamento.getDataConsulta() + ", Paciente: " + agendamento.getNomePaci() + ", Médico: " + agendamento.getNomeMedic());
        System.out.println("Dependente - Nome: " + dependente.getNomeDepend() + ", ID Paciente: " + dependente.getIdPaciente());
    }
}
