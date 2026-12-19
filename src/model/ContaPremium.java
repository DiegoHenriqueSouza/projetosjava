package model;

public class ContaPremium extends Conta {

    private double limite;

    public ContaPremium(String nome, double saldo, int numeroConta, double limite) {
        super(nome, saldo, numeroConta);
        this.limite = limite;
    }

    @Override
    public ResultadoOperacao sacar(double valorDigitado) {
        if (valorDigitado <= 0) {
            return ResultadoOperacao.VALOR_INVALIDO;
        }

        if (valorDigitado <= getSaldo()){
            setSaldo(getSaldo() - valorDigitado);
            return ResultadoOperacao.SAQUE_REALIZADO;
        }

        if (valorDigitado <= getSaldo() + limite) {
            double excedente = valorDigitado - getSaldo();
            setSaldo(getSaldo() - valorDigitado);
            limite -= excedente;
            return ResultadoOperacao.SAQUE_REALIZADO;
        }

        return ResultadoOperacao.SALDO_INSUFICIENTE;

    }
}
