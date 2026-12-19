package model;

public class Transacao {

    private Conta contaOperacao;
    private double valorOperacao;
    private ResultadoOperacao tipoOperacao;

    public Transacao(Conta contaOperacao, double valorOperacao, ResultadoOperacao tipoOperacao) {
        this.contaOperacao = contaOperacao;
        this.valorOperacao = valorOperacao;
        this.tipoOperacao = tipoOperacao;
    }

    public Conta getContaOperacao() {
        return contaOperacao;
    }

    public double getValorOperacao() {
        return valorOperacao;
    }

    public ResultadoOperacao getTipoOperacao() {
        return tipoOperacao;
    }
}
