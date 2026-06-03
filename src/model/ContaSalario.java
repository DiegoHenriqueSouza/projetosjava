package model;

public class ContaSalario extends Conta{

    private int limiteSaque = 3;
    private int saquesRealizados = 1;

    public ContaSalario(String nome, double saldo, int numeroConta) {
        super(nome, saldo, numeroConta);
    }

    public int getLimiteSaque() {
        return limiteSaque;
    }

    public int getSaquesRealizados() {
        return saquesRealizados;
    }
    public void maisUmSaque (){
        saquesRealizados++;
    }
}
