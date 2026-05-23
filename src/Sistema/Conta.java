package Sistema;

public class Conta {

    private String nome;
    private double saldo;
    private int numeroConta;

    public Conta(String nome, double saldo ,int numeroConta) {
        this.nome = nome;
        this.saldo = saldo;
        this.numeroConta = numeroConta;
    }

    public Conta criaConta(){
        return new Conta(this.nome, this.saldo, this.numeroConta);
    }

    public void depositar(double valorDigitado) {
        if (valorDigitado < 0){
            System.out.println("Valor Inválido!, DEPÓSITO NÃO PODE SER NEGATIVO !");
            System.out.println("Transação CANCELADA!....");
        }else {
            this.saldo += valorDigitado;
            System.out.println("Deposito concluido !");
        }

    }

    public void sacar(double valorDigitado) {
        if (valorDigitado < 0) {
            System.out.println("Valor Inválido, NÃO PODE NEGATIVO !");
            System.out.println("Transação CANCELADA!....");
        } else if (saldo < valorDigitado) {
            System.out.println("Valor insuficiente, SALDO MENOR QUE VALOR DO SAQUE !");
            System.out.println("Transação CANCELADA!....");
        } else {
            saldo -= valorDigitado;
            System.out.println("Saque Realizado com sucesso !");
        }
    }
    public void exibirInformacoes(){
        System.out.println("Conta: " + numeroConta);
        System.out.println("Nome: " + nome);
        System.out.printf("Saldo: R$%.2f\n" , saldo);

    }
}
