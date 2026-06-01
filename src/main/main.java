package main;

import model.Conta;
import model.Menu;

public class main {
    static void main(String[] args) {
        Conta conta1 = new Conta("Heloisa", 100, 18);
        Conta conta2 = new Conta("Diego", 2000000, 22);
        Menu menuUsuario = new Menu();
        menuUsuario.menuOpcoes(conta1);
    }
}
