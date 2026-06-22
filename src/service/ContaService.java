package service;

import model.Conta;
import model.ResultadoOperacao;

public class ContaService {

    public void exibirInformacoes(Conta conta) {
        System.out.println("Conta: " + conta.getNumeroConta());
        System.out.println("Nome: " + conta.getNome());
        System.out.printf("Saldo: R$%.2f\n", conta.getSaldo());
    }

    public void depositar(Conta conta, double valorDigitado) {
        if (valorDigitado <= 0) {
            System.out.println(ResultadoOperacao.VALOR_INVALIDO.getMensagem());
            return;
        }

        conta.setSaldo(conta.getSaldo() + valorDigitado);
        System.out.println(ResultadoOperacao.DEPOSITO_REALIZADO.getMensagem());
    }

    public void sacar(Conta conta, double valorDigitado) {
        ResultadoOperacao resultado = conta.sacar(valorDigitado);
        System.out.println(resultado.getMensagem());
    }
}
