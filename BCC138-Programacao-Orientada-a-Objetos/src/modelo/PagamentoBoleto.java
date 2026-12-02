package modelo;

public class PagamentoBoleto extends Pagamento{
    public PagamentoBoleto(double preco){
        super(preco);
    }
    
    @Override
    public double calcularTotal(){
        return getPreco();
    }
}