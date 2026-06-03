package model;

public class ContaCorrente extends Conta{

    private double taxaSaque = 5;

    public ContaCorrente(String nome, double saldo, int numeroConta, int taxaSaque) {
        super(nome, saldo, numeroConta);
    }

    public double getTaxaSaque() {
        return taxaSaque;
    }
}
