package service;

import model.Conta;
import model.ContaCorrente;
import model.ContaPremium;
import model.ContaSalario;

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
        } else if (conta instanceof ContaCorrente contaCorrente) {
            conta.setSaldo(conta.getSaldo() - (valorDigitado + contaCorrente.getTaxaSaque()));
            System.out.println("Saque Realizado com sucesso !");
        } else if (conta instanceof ContaSalario contaSalario) {
            if (contaSalario.getSaquesRealizados() >= contaSalario.getLimiteSaque()) {
                System.out.println("Limite Diário atingido, tente novamente mais tarde");
            } else {
                conta.setSaldo(conta.getSaldo() - valorDigitado);
                contaSalario.maisUmSaque();
            }
        } else if (conta instanceof ContaPremium) {
            conta.setSaldo(conta.getSaldo() - valorDigitado);
        }
    }
}
