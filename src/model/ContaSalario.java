package model;

public class ContaSalario extends Conta {

    private int limiteSaque = 3;
    private int saquesRealizados = 0;

    public ContaSalario(String nome, double saldo, int numeroConta) {
        super(nome, saldo, numeroConta);
    }

    @Override
    public ResultadoOperacao sacar(double valorDigitado) {
        if (valorDigitado <= 0) {
            return ResultadoOperacao.VALOR_INVALIDO;
        }

        if (saquesRealizados >= limiteSaque) {
            return ResultadoOperacao.LIMITE_SAQUE_ATINGIDO;
        }

        if (valorDigitado <= getSaldo()) {
            setSaldo(getSaldo() - valorDigitado);
            saquesRealizados++;
            return ResultadoOperacao.SAQUE_REALIZADO;
        }

        return ResultadoOperacao.SALDO_INSUFICIENTE;
    }
}
