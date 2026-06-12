package main;

import model.*;

public class Main {
    public static void main(String[] args) {
        Conta contaSalario = new ContaSalario("Conta Salario", 2000, 1);
        Conta contaCorrente = new ContaCorrente("Conta Corrente ", 2000, 2, 5);
        Conta contaPremium = new ContaPremium("Conta Premium", 2000, 3, 2000);
        Menu menuUsuario = new Menu();
        menuUsuario.menuOpcoes(contaSalario);
    }
}
