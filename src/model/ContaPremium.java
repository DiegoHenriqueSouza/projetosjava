package model;

public class ContaPremium extends Conta {

    private double limite;

    public ContaPremium(String nome, double saldo, int numeroConta, double limite) {
        super(nome, saldo, numeroConta);
        this.limite = limite;
    }

    @Override
    public boolean sacar(double valorDigitado) {
        if (valorDigitado <= getSaldo() + limite) {
            setSaldo(getSaldo() - valorDigitado);
            return true;
        }
        return false;
    }
}
