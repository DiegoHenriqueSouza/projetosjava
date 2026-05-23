package main;

import java.util.Scanner;

public class main {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int opcao = 1;
        double saldo = 2000.00;
        double valorDeposito;
        double valorSaque = 0;

        while (opcao != 0) {
            System.out.println("MENU DE OPÇÕES");
            System.out.println("----- Escolha a opção -----");
            System.out.println("1 - Depositar");
            System.out.println("2 - Sacar");
            System.out.println("3 - Consultar Saldo");
            System.out.println("0 - Sair");
            opcao = scanner.nextInt();

            if (opcao > 3 || opcao < 0) {
                System.out.println("Opção Inválida !, Escolha de 1 a 3");
            }

            switch (opcao) {
                case 1:
                    System.out.println("===== FUNÇÃO DE DEPOSITO =====");
                    System.out.println();

                    System.out.print("Digite o valor desejado para depositar: ");
                    valorDeposito = scanner.nextDouble();

                    if (valorDeposito < 0) {
                        System.out.println("Valor Inválido!, DEPÓSITO NÃO PODE SER NEGATIVO !");
                        System.out.println("Transação CANCELADA!....");
                        break;
                    } else if (valorDeposito > 0) {
                        saldo = valorDeposito + saldo;
                        System.out.println("Deposito concluido !");
                        break;
                    }
                case 2:
                    System.out.println("===== FUNÇÃO DE SAQUE =====");
                    System.out.println();

                    System.out.print("Digite o valor do saque: ");
                    valorSaque = scanner.nextDouble();
                    if (valorSaque < 0) {
                        System.out.println("Valor Inválido, NÃO PODE NEGATIVO !");
                        System.out.println("Transação CANCELADA!....");
                        break;
                    } else if (valorSaque > saldo || saldo < 0) {
                        System.out.println("Valor insuficiente, SALDO MENOR QUE VALOR DO SAQUE !");
                        System.out.println("Transação CANCELADA!....");
                        break;
                    } else {
                        saldo = saldo - valorSaque;
                        System.out.println("Saque Realizado com sucesso !");
                        break;
                    }
                case 3:
                    System.out.println("===== FUNÇÃO CONSULTAR SALDO =====");
                    System.out.printf(" seu Saldo atual é de R$%.2f\n", saldo);
                    break;

                case 0:
                    System.out.println("Saindo......");
                    break;
            }
        }
    }
}
