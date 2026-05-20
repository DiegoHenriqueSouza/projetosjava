package main;

import java.util.Scanner;

public class main {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String usuario;
        double saldo = 2100.00;
        double valorDeposito;
        double valorSaque = 0;

        System.out.println("Qual nome do Usuário: ");
        usuario = scanner.nextLine();
        if (usuario.isEmpty()) {
            System.out.println("Usuario inválido, login Cancelado!");
        } else {

            System.out.println("BEM VINDO DE VOLTA, " + usuario.toUpperCase());
            System.out.println();

            System.out.printf("Seu saldo é de: R$%.2f\n", saldo);
            System.out.println();

            System.out.println("===== FUNÇÃO DE DEPOSITO =====");
            System.out.println();

            System.out.print("Digite o valor desejado para depositar: ");
            valorDeposito = scanner.nextDouble();

            saldo = valorDeposito + saldo;

            System.out.println("Deposito concluido !");

            System.out.println("===== FUNÇÃO DE SAQUE =====");
            System.out.println();
            System.out.printf("Seu saldo agora é de: R$%.2f\n", saldo);

            System.out.print("Digite o valor do saque: ");
            valorSaque = scanner.nextDouble();
            if (valorSaque > saldo || saldo < 0) {
                System.out.println("Valor insuficiente, operação cancelada !");
            } else {
                saldo = saldo - valorSaque;
                System.out.println("Saque Realizado com sucesso !");
            }

            System.out.println("===== FUNÇÃO CONSULTAR SALDO =====");
            System.out.print(usuario);
            System.out.printf(" seu Saldo atual é de R$%.2f\n", saldo);
        }
    }
}
