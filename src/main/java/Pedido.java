package main.java;

public class Pedido {

    private double valor;

    public Pedido(double valor) {
        this.valor = valor;
    }

    public double getValor() {
        return valor;
    }

    public double pagar(FormaPagamento formaPagamento) {
        return formaPagamento.pagar(valor);
    }
}
