package service;

import model.Conta;

public class ContaService {

    public void exibirInformacoes(Conta conta) {
        System.out.println("Conta: " + conta.getNumeroConta());
        System.out.println("Nome: " + conta.getNome());
        System.out.printf("Saldo: R$%.2f\n", conta.getSaldo());

    }

    public void depositar(Conta conta, double valorDigitado) {
        if (valorDigitado <= 0) {
            System.out.println("Valor Inválido!, DEPÓSITO NÃO PODE SER NEGATIVO !");
            System.out.println("Transação CANCELADA!....");
        } else {
            conta.setSaldo(conta.getSaldo() + valorDigitado);
            System.out.println("Deposito concluido !");
        }

    }

    public void sacar(Conta conta, double valorDigitado) {
        if (valorDigitado <= 0) {
            System.out.println("Falha no saque, VALOR DIGITADO É NEGATIVO OU ZERO !");
        } else {
            boolean aprovadoSacar = conta.sacar(valorDigitado);
            if (aprovadoSacar) {
                System.out.println("Saque Realizado");
            } else {
                System.out.println("Falha no saque");
            }
        }
    }
}
