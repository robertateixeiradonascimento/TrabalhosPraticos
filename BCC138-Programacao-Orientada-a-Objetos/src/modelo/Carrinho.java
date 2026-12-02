package modelo;

import java.util.ArrayList;
import java.util.List;
import excecoes.EstoqueInsuficienteException;

public class Carrinho{
    private List<ItemCarrinho> carrinho;

    public Carrinho(){
        this.carrinho = new ArrayList<>();
    }

    private ItemCarrinho buscarItem(int codigo){
        for(ItemCarrinho item : carrinho){
            if(item.getProduto().getCodigo() == codigo){
                return item;
            }
        }
        return null;
    }

    public void adicionarItem(Produto produto, int quantidade) throws EstoqueInsuficienteException{
        if(produto == null || quantidade <= 0){
            return;
        }
        ItemCarrinho igual = buscarItem(produto.getCodigo());
        if(igual != null){
            int novaQuantidade = igual.getQuantidade() + quantidade;
            if(!produto.temEstoqueDisponivel(novaQuantidade)){
                throw new EstoqueInsuficienteException("Estoque Insuficiente!");
            }
            igual.setQuantidade(novaQuantidade);
            return;
         }
        
        if(!produto.temEstoqueDisponivel(quantidade)){
            throw new EstoqueInsuficienteException("Estoque insuficiente!");
        }
        carrinho.add(new ItemCarrinho(produto, quantidade));
    
    }
    
    public double calcularSubTotal(){
        return somarSubTotal(carrinho);
    }

    public static double somarSubTotal(List<ItemCarrinho> carrinho){
        double sub = 0.0;
        for(ItemCarrinho i : carrinho){
            sub += (i.getProduto().getPreco() * i.getQuantidade());
        }
        return sub;
    }

    public double calcularFreteTotal(){
       return somarFrete(carrinho);
    }

     public static double somarFrete(List<ItemCarrinho> carrinho){
        if(somarSubTotal(carrinho) >= 300.0 || carrinho.isEmpty()){
            return 0.0;
        }
        boolean produtoFisico = false;
        double freteTotal = 0.0;
        for(ItemCarrinho item : carrinho){
            if(item.getProduto() instanceof ProdutoFisico){
              produtoFisico = true;
            }
            freteTotal += (item.getProduto().calcularFrete(item.getQuantidade()));
        }
        if(produtoFisico){
            return freteTotal + 5.0;
        }
        else{
            return freteTotal; 
        }
    }

    public List<ItemCarrinho> getItemCarrinho(){
       return new ArrayList<>(carrinho);
    }
    public void limparCarrinho() {
        carrinho.clear();
    }

    public void removerItem(int codigo){
        ItemCarrinho item = buscarItem(codigo);
        if(item != null){
            carrinho.remove(item);
        }
    }

    public void alterarQuantidade(int codigo, int novaQuantidade) throws EstoqueInsuficienteException{
        if(novaQuantidade <= 0){
            removerItem(codigo);
            return;
        }

        ItemCarrinho item = buscarItem(codigo);
        if(item != null){
            if(!item.getProduto().temEstoqueDisponivel(novaQuantidade)){
                throw new EstoqueInsuficienteException("Estoque Insuficiente.");
            }
            item.setQuantidade(novaQuantidade);
        }
    }


}