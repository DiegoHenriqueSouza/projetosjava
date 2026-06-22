package model;

public class ContaCorrente extends Conta {

    private double taxaSaque;

    public ContaCorrente(String nome, double saldo, int numeroConta, int taxaSaque) {
        super(nome, saldo, numeroConta);
        this.taxaSaque = taxaSaque;
    }

    public double getTaxaSaque() {
        return taxaSaque;
    }

    @Override
    public ResultadoOperacao sacar(double valorDigitado) {
        if (valorDigitado <= 0) {
            return ResultadoOperacao.VALOR_INVALIDO;
        }

        double totTaxa = (valorDigitado * taxaSaque) / 100;
        if (valorDigitado + totTaxa <= getSaldo()) {
            setSaldo(getSaldo() - (valorDigitado + totTaxa));
            return ResultadoOperacao.SAQUE_REALIZADO;
        }

        return ResultadoOperacao.SALDO_INSUFICIENTE;
    }
}
