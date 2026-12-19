package service;

import model.Conta;
import model.ResultadoOperacao;
import model.Transacao;
import util.No;
import util.Pilha;

public class ContaService {

    private Pilha historicoOperacoes = new Pilha();

    public void exibirInformacoes(Conta conta) {
        System.out.println("Conta: " + conta.getNumeroConta());
        System.out.println("Nome: " + conta.getNome());
        System.out.printf("Saldo: R$%.2f\n", conta.getSaldo());
    }

    public void depositar(Conta conta, double valorDigitado) {
        if (valorDigitado <= 0) {
            System.out.println(ResultadoOperacao.VALOR_INVALIDO.getMensagem());
            return;
        }

        conta.setSaldo(conta.getSaldo() + valorDigitado);
        historicoOperacoes.push(new No(new Transacao(conta, valorDigitado, ResultadoOperacao.DEPOSITO_REALIZADO)));
        System.out.println(ResultadoOperacao.DEPOSITO_REALIZADO.getMensagem());
    }

    public void sacar(Conta conta, double valorDigitado) {
        ResultadoOperacao resultado = conta.sacar(valorDigitado);
        if (resultado == ResultadoOperacao.SAQUE_REALIZADO){
            historicoOperacoes.push(new No(new Transacao(conta, valorDigitado, ResultadoOperacao.SAQUE_REALIZADO)));

        }
        System.out.println(resultado.getMensagem());
    }

    public void desfazerUltimaOperacao(){
        No noRemovido = historicoOperacoes.pop();
        if (noRemovido == null){
            System.out.println(ResultadoOperacao.NAO_HA_OPERACOES.getMensagem());
        }else {
            Transacao transacao = noRemovido.getDadoTransacao();
            if (transacao.getTipoOperacao() == ResultadoOperacao.DEPOSITO_REALIZADO){
                transacao.getContaOperacao().setSaldo(transacao.getContaOperacao().getSaldo() - transacao.getValorOperacao());
            } else if (transacao.getTipoOperacao() == ResultadoOperacao.SAQUE_REALIZADO) {
                transacao.getContaOperacao().setSaldo(transacao.getContaOperacao().getSaldo() + transacao.getValorOperacao());
            }
        }
    }
}
