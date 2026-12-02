package excecoes; // ajuste para o nome do pacote que você estiver usando

public class ParcelasInvalidasException extends Exception {
    public ParcelasInvalidasException(String mensagem) {
        super(mensagem);
    }
}