package org.example;

public class ServicoConsultaVeterinaria implements IServico {

    @Override
    public String executar() {
        return "Consulta realizada";
    }

    @Override
    public String cancelar() {
        return "Consulta cancelada";
    }
}
