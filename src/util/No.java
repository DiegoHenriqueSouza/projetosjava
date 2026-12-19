package util;

import model.Transacao;

public class No {

    private Transacao dadoTransacao;
    private No refNo;

    public No(Transacao dadoTransacao) {
        this.dadoTransacao = dadoTransacao;
        this.refNo = null;
    }

    public Transacao getDadoTransacao() {
        return dadoTransacao;
    }

    public No getRefNo() {
        return refNo;
    }

    public void setRefNo(No refNo) {
        this.refNo = refNo;
    }

}
