package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ServicoHospedagemTest {

    @Test
    void deveExecutarHospedagem() {
        IServico servico = ServicoFactory.obterServico("Hospedagem");
        assertEquals("Hospedagem efetivada", servico.executar());
    }

    @Test
    void deveCancelarHospedagem() {
        IServico servico = ServicoFactory.obterServico("Hospedagem");
        assertEquals("Hospedagem cancelada", servico.cancelar());
    }
}