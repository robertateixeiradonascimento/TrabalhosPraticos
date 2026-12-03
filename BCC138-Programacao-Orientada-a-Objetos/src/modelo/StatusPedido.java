package modelo;

public enum StatusPedido{
    //ciclos do pedido
    CANCELADO("Cancelado"),
    AGUARDANDO_PAGAMENTO("Aguardando Pagamento"),
    CONFIRMADO("Confirmado"),
    FINALIZADO("Finalizado");

    private final String descricao;

    StatusPedido(String descricao){
        this.descricao = descricao;
    }

    public String getDescricao(){
        return descricao;
    }
}