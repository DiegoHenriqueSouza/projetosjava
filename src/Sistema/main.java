package Sistema;

public class main {
    static void main(String[] args) {
        Conta conta1 = new Conta("Diego", 2000, 1);
        Menu menuUsuario = new Menu();
        menuUsuario.menuOpcoes(conta1);
    }
}
