package model;

public class ContaSalario extends Conta {

    private int limiteSaque = 3;
    private int saquesRealizados = 0;

    public ContaSalario(String nome, double saldo, int numeroConta) {
        super(nome, saldo, numeroConta);
    }

    @Override
    public boolean sacar(double valorDigitado) {
        if (saquesRealizados >= limiteSaque) {
            return false;
        }
        if (valorDigitado <= getSaldo()) {
            setSaldo(getSaldo() - valorDigitado);
            saquesRealizados++;
            return true;
        }
        return false;
    }
}
