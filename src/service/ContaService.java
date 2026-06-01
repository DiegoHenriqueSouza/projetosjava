package service;

import model.Conta;

public class ContaService {
    public void exibirInformacoes(Conta conta) {
        System.out.println("Conta: " + conta.getNumeroConta());
        System.out.println("Nome: " + conta.getNome());
        System.out.printf("Saldo: R$%.2f\n", conta.getSaldo());

    }

    public void depositar(Conta conta, double valorDigitado) {
        if (valorDigitado < 0) {
            System.out.println("Valor Inválido!, DEPÓSITO NÃO PODE SER NEGATIVO !");
            System.out.println("Transação CANCELADA!....");
        } else {
            conta.setSaldo(conta.getSaldo() + valorDigitado);
            System.out.println("Deposito concluido !");
        }

    }

    public void sacar(Conta conta, double valorDigitado) {
        if (valorDigitado < 0) {
            System.out.println("Valor Inválido, NÃO PODE NEGATIVO !");
            System.out.println("Transação CANCELADA!....");
        } else if (conta.getSaldo() < valorDigitado) {
            System.out.println("Valor insuficiente, SALDO MENOR QUE VALOR DO SAQUE !");
            System.out.println("Transação CANCELADA!....");
        } else {
            conta.setSaldo(conta.getSaldo() - valorDigitado);
            System.out.println("Saque Realizado com sucesso !");
        }
    }
}
