package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ServicoBanhoTest {

    @Test
    void deveExecutarBanho() {
        IServico servico = ServicoFactory.obterServico("Banho");
        assertEquals("Banho realizado", servico.executar());
    }

    @Test
    void deveCancelarBanho() {
        IServico servico = ServicoFactory.obterServico("Banho");
        assertEquals("Banho cancelado", servico.cancelar());
    }
}