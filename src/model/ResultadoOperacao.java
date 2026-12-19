package model;

public enum ResultadoOperacao {
    DEPOSITO_REALIZADO("Deposito realizado com sucesso."),
    SAQUE_REALIZADO("Saque realizado com sucesso."),
    VALOR_INVALIDO("Valor invalido. Informe um valor maior que zero."),
    SALDO_INSUFICIENTE("Saldo insuficiente para realizar a operacao."),
    LIMITE_SAQUE_ATINGIDO("Limite de saques atingido."),
    NAO_HA_OPERACOES("Não há operações para desfazer");

    private final String mensagem;

    ResultadoOperacao(String mensagem) {
        this.mensagem = mensagem;
    }

    public String getMensagem() {
        return mensagem;
    }
}
