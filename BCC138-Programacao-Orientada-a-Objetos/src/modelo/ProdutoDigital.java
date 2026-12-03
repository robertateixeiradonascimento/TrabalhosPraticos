package modelo;

public class ProdutoDigital extends Produto{
    private double tamanho;
    private String link;

    public ProdutoDigital(int codigo, String nome, String descricao, String categoria, double preco, int estoque, double tamanho, String link){
        super(codigo, nome, descricao, categoria, preco, estoque);
        this.tamanho = tamanho;
        this.link = link;
    }

    public void setTamanho(double tamanho){
        this.tamanho = tamanho;
    }
    public void setLink(String link){
        this.link = link;
    }

    public double getTamanho(){
        return tamanho;
    }
    public String getLink(){
        return link;
    }
    //sobrescrita dos metodos de Pedido
    @Override
    public void reduzirEstoque(int quantidade){
    }
    @Override
    public void reporEstoque(int quantidade){
    }
    @Override
    public boolean temEstoqueDisponivel(int quantidade){
       return true;
    }
    @Override
    public double calcularFrete(int quantidade){
        return 0.0;
    }
}