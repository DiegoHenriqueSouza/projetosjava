package util;

public class Fila<T> {

    private No<T> refEntradaFila;

    public Fila() {
        this.refEntradaFila = null;
    }

    public boolean isEmpty(){
        return refEntradaFila == null ? true : false;
    }

    public void enqueue(T object){
        No novoNo = new No(object);
        novoNo.setRefNo(refEntradaFila);
        refEntradaFila = novoNo;
    }

    public T first(){
        if (!this.isEmpty()){
            No primeiroNo = refEntradaFila;
            while (true){
                if (primeiroNo.getRefNo() != null){
                    primeiroNo = primeiroNo.getRefNo();
                }else {
                    break;
                }
            }
            return (T) primeiroNo.getObject();
        }
        return null;
    }

    public T dequeue(){
        if (!this.isEmpty()){
            No primeiroNo = refEntradaFila;
            No noAuxiliar = refEntradaFila;
            while (true){
                if (primeiroNo.getRefNo() != null){
                    noAuxiliar = primeiroNo;
                    primeiroNo = primeiroNo.getRefNo();
                }else if (primeiroNo == refEntradaFila) {
                    refEntradaFila = null;
                }else {
                    noAuxiliar.setRefNo(null);
                    break;
                }
            }
            return (T) primeiroNo.getObject();
        }
        return null;
    }

}
