package modelo;

import excecoes.EstoqueInsuficienteException;


public class ProdutoFisico extends Produto{
    private double peso;

    public ProdutoFisico(int codigo, String nome, String descricao, String categoria, double preco, int estoque, double peso){
        super(codigo, nome, descricao, categoria, preco, estoque);
        this.peso = peso;
    }

    public void setPeso(double peso){
       this.peso = peso;
    }

    public double getPeso(){
        return peso;
    }
    //sobrescrita dos metodos da classe Pedido
    @Override
    //analisa se há estoque suficiente para ser retirado, caso nao lança a excessao
    public void reduzirEstoque(int quantidade)throws EstoqueInsuficienteException{
         if(quantidade <= 0){
            throw new IllegalArgumentException("A quantidade deve ser maior que zero.");
        }
        int novoEstoque;
        novoEstoque = getEstoque() - quantidade;
        if(novoEstoque >= 0){
           setEstoque(novoEstoque);
        }
        else{
           throw new EstoqueInsuficienteException("Não há estoque suficiente para o produto: " + getNome());
        }

    }
    @Override
    public void reporEstoque(int quantidade){
        if(quantidade <= 0){
            throw new IllegalArgumentException("A quantidade deve ser maior que zero.");
        }
        int novoEstoque;
        novoEstoque = getEstoque() + quantidade;
        setEstoque(novoEstoque);
    }
    @Override
    public double calcularFrete(int quantidade){
        return 2.0 * peso * quantidade;
    
    }
    //analisa o estoque disponivel e retorna se pode ser retirado ou nao
    @Override
    public boolean temEstoqueDisponivel(int quantidade){
        return quantidade > 0 && getEstoque() >= quantidade;
    }
}