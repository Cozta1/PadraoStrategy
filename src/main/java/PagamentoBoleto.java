package main.java;

public class PagamentoBoleto implements FormaPagamento {

    private static final double TARIFA = 3.50;
    private static final int DIAS_VENCIMENTO = 3;

    public double pagar(double valor) {
        return valor + TARIFA;
    }

    public int getDiasVencimento() {
        return DIAS_VENCIMENTO;
    }
}
