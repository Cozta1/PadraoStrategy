package test.java;

import main.java.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PedidoTest {

    @Test
    void devePagarComPix() {
        Cliente cliente = new Cliente("Joao");
        cliente.pagarComPix(100.00);
        assertEquals(100.00, cliente.getUltimoPagamento());
    }

    @Test
    void devePagarComDebitoComDesconto() {
        Cliente cliente = new Cliente("Joao");
        cliente.pagarComDebito(100.00);
        assertEquals(95.00, cliente.getUltimoPagamento());
    }

    @Test
    void devePagarComCreditoSemJuros() {
        Cliente cliente = new Cliente("Joao");
        cliente.pagarComCredito(100.00, 1);
        assertEquals(100.00, cliente.getUltimoPagamento());
    }

    @Test
    void devePagarComCreditoParceladoComJuros() {
        Cliente cliente = new Cliente("Joao");
        cliente.pagarComCredito(100.00, 3);
        assertEquals(100.00 * Math.pow(1.02, 3), cliente.getUltimoPagamento());
    }

    @Test
    void devePagarComBoletoComTarifa() {
        Cliente cliente = new Cliente("Joao");
        cliente.pagarComBoleto(100.00);
        assertEquals(103.50, cliente.getUltimoPagamento());
    }

    @Test
    void naoDevePagarComCreditoComParcelasInvalidas() {
        try {
            Cliente cliente = new Cliente("Joao");
            cliente.pagarComCredito(100.00, 0);
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Número de parcelas inválido", e.getMessage());
        }
    }
}
