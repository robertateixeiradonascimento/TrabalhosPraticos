package modelo;

public class PagamentoBoleto extends Pagamento{
    public PagamentoBoleto(double preco){
        super(preco);
    }
    //sobrescrita do calcularTotal(): retorna o valor normal
    @Override
    public double calcularTotal(){
        return getPreco();
    }
}