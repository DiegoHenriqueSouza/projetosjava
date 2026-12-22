package main;

import model.*;
import util.Fila;

public class Main {
    public static void main(String[] args) {
        Fila<Conta> filaAtendimento = new Fila<>();
        Menu menu = new Menu();
        filaAtendimento.enqueue(new ContaCorrente("Diego", 2000, 1, 10));
        filaAtendimento.enqueue(new ContaSalario("ContaSalario", 800, 2));
        filaAtendimento.enqueue(new ContaPremium("ContaPremium",  10000, 7, 30000));


        while (!filaAtendimento.isEmpty()){
            Conta contaAtual = filaAtendimento.dequeue();
            System.out.println("=== Bem Vindo de Volta === " + contaAtual.getNome());
            menu.menuOpcoes(contaAtual);
        }

    }
}
