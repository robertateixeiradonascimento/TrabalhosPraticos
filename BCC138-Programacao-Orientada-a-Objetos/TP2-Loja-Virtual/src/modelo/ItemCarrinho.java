package modelo;

public class ItemCarrinho{
    private Produto produto;
    private int quantidade;

    public ItemCarrinho(Produto produto, int quantidade){
        this.produto = produto;
        this.quantidade = quantidade;
    }

    public void setQuantidade(int quantidade){
        this.quantidade = quantidade;
    }
    public void setProduto(Produto produto){
        this.produto = produto;
    }

    public int getQuantidade(){
        return quantidade;
    }
    public Produto getProduto(){
        return produto;
    }
    
    public double calcularFrete(){
        return produto.calcularFrete(quantidade);
    }
   
}