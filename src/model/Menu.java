package model;

import service.ContaService;

import java.util.Scanner;

public class Menu {
    Scanner scanner = new Scanner(System.in);
    ContaService service = new ContaService();

    public int opcao = 1;
    public double valorDeposito;
    public double valorSaque;

    public void menuOpcoes(Conta conta) {
        while (opcao != 0) {
            System.out.println("MENU DE OPÇÕES");
            System.out.println("----- Escolha a opção -----");
            System.out.println("1 - Depositar");
            System.out.println("2 - Sacar");
            System.out.println("3 - Consultar Saldo");
            System.out.println("4 - Reverter Operação");
            System.out.println("0 - Sair");

            if (scanner.hasNextInt()) {
                opcao = scanner.nextInt();
            } else {
                System.out.println("Opção Inválida. Digite apenas numeros.");
                scanner.next();
                continue;
            }

            switch (opcao) {
                case 1:
                    System.out.println("===== FUNÇÃO DE DEPOSITO =====");
                    System.out.println();

                    System.out.print("Digite o valor desejado para depositar: ");
                    if (scanner.hasNextDouble()) {
                        valorDeposito = scanner.nextDouble();
                        service.depositar(conta, valorDeposito);
                        break;
                    } else {
                        System.out.println("Valor inválido. Digite apenas numeros. ");
                        scanner.next();
                        break;
                    }
                case 2:
                    System.out.println("===== FUNÇÃO DE SAQUE =====");
                    System.out.println();

                    System.out.print("Digite o valor do saque: ");
                    if (scanner.hasNextDouble()) {
                        valorSaque = scanner.nextDouble();
                        service.sacar(conta, valorSaque);
                        break;
                    } else {
                        System.out.println("Valor inválido. Digite apenas numeros. ");
                        scanner.next();
                        break;
                    }
                case 3:
                    System.out.println("===== FUNÇÃO CONSULTAR SALDO =====");
                    service.exibirInformacoes(conta);
                    break;
                case 4:
                    System.out.println("===== FUNÇÃO DESFAZER OPERAÇÃO =====");
                    service.desfazerUltimaOperacao();
                    break;
                case 0:
                    System.out.println("Saindo.....");
                    break;
                default:
                    System.out.println("Opção Inválida. Escolha uma opção do menu. ");
                    break;
            }
        }
    }
}
