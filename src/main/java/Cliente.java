package main.java;

public class Cliente {

    private String nome;
    private double ultimoPagamento;

    public Cliente(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public double getUltimoPagamento() {
        return ultimoPagamento;
    }

    public void pagarComPix(double valor) {
        Pedido pedido = new Pedido(valor);
        this.ultimoPagamento = pedido.pagar(new PagamentoPix());
    }

    public void pagarComDebito(double valor) {
        Pedido pedido = new Pedido(valor);
        this.ultimoPagamento = pedido.pagar(new PagamentoCartaoDebito());
    }

    public void pagarComCredito(double valor, int parcelas) {
        Pedido pedido = new Pedido(valor);
        this.ultimoPagamento = pedido.pagar(new PagamentoCartaoCredito(parcelas));
    }

    public void pagarComBoleto(double valor) {
        Pedido pedido = new Pedido(valor);
        this.ultimoPagamento = pedido.pagar(new PagamentoBoleto());
    }
}
