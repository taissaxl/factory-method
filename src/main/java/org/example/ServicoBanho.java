package org.example;

public class ServicoBanho implements IServico {

    @Override
    public String executar() {
        return "Banho realizado";
    }

    @Override
    public String cancelar() {
        return "Banho cancelado";
    }
}