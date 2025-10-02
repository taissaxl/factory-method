package org.example;

public class ServicoTosa implements IServico {

    @Override
    public String executar() {
        return "Tosa realizada";
    }

    @Override
    public String cancelar() {
        return "Tosa cancelada";
    }
}
