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
    public boolean sacar(double valorDigitado) {
        double totTaxa = (valorDigitado * taxaSaque) / 100;
        if (valorDigitado + totTaxa <= getSaldo()) {
            setSaldo(getSaldo() - (valorDigitado + totTaxa));
            return true;
        }
        return false;
    }
}
