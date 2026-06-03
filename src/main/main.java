package main;

import model.*;

public class main {
    static void main(String[] args) {
        Conta contaSalario = new ContaSalario("Conta Salario", 100, 1);
        Conta contaCorrente = new ContaCorrente("Conta Corrente ", 1000, 2, 5);
        Conta contaPremium = new ContaPremium("Conta Premium", 10000, 3);
        Menu menuUsuario = new Menu();
        menuUsuario.menuOpcoes(contaPremium);
    }
}
