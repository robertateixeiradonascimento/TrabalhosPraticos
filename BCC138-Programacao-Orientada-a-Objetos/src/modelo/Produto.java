package modelo;

import excecoes.EstoqueInsuficienteException;

public abstract class Produto{
    private int codigo;
    private String nome;
    private String descricao;
    private String categoria;
    private double preco;
    private int estoque;

    public Produto(int codigo, String nome, String descricao, String categoria, double preco, int estoque){
        this.codigo = codigo;
        this.nome = nome;
        this.descricao = descricao;
        this.categoria = categoria;
        this.preco = preco;
        this.estoque = estoque;
    }

    public void setCodigo(int codigo){
        this.codigo = codigo;
    }
    public void setNome(String nome){
        this.nome = nome;
    } 
    public void setDescricao(String descricao){
        this.descricao = descricao;
    }
    public void setCategoria(String categoria){
        this.categoria = categoria;
    }
    public void setPreco(double preco){
        this.preco = preco;
    }
    public void setEstoque(int estoque){
        this.estoque = estoque;
    }

    public int getCodigo(){
        return codigo;
    }
    public String getNome(){
        return nome;
    } 
    public String getDescricao(){
        return descricao;
    }
    public String getCategoria(){
       return categoria;
    }
    public double getPreco(){
        return preco;
    }
    public int getEstoque(){
        return estoque;
    }

    public void reduzirEstoque(int quantidade) throws EstoqueInsuficienteException{
        this.estoque -= quantidade;
    }
    public void reporEstoque(int quantidade){
        this.estoque += quantidade;
    }
    //metodos implementados nas classes que herdam de Pedido
    public abstract double calcularFrete(int quantidade);
    public abstract boolean temEstoqueDisponivel(int quantidade);
}