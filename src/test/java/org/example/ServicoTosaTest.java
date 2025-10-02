package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ServicoTosaTest {

    @Test
    void deveExecutarTosa() {
        IServico servico = ServicoFactory.obterServico("Tosa");
        assertEquals("Tosa realizada", servico.executar());
    }

    @Test
    void deveCancelarTosa() {
        IServico servico = ServicoFactory.obterServico("Tosa");
        assertEquals("Tosa cancelada", servico.cancelar());
    }
}
