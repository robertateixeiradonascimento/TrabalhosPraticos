package modelo;

import excecoes.ParcelasInvalidasException;


public class PagamentoCartao extends Pagamento{
    private int quantidade;

    public PagamentoCartao(double preco, int quantidade) throws ParcelasInvalidasException{
        super(preco);
        if(quantidade < 1 || quantidade > 6){
            throw new ParcelasInvalidasException("Quantidade de parcelas invalidas!");
        }
        else{
            this.quantidade = quantidade;
        }
    }

    public void setQuantidade(int quantidade) throws ParcelasInvalidasException{
        if(quantidade < 1 || quantidade > 6){
            throw new ParcelasInvalidasException("Quantidade de parcelas invalidas!");
        }
        else{
            this.quantidade = quantidade;
        }
    }

    public int getQuantidade(){
        return quantidade;
    }

    @Override
    public double calcularTotal(){
        if(this.quantidade <= 3){
            return getPreco();
        }
        else{
            return (1 + (0.02 * this.quantidade)) * getPreco();
        }
        
    }
    public double getValorParcela(){
        return calcularTotal() / quantidade;
    }
}