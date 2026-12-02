package modelo;

public class PagamentoPix extends Pagamento{
    public PagamentoPix(double preco){
        super(preco);
    }
    
    @Override
    public double calcularTotal(){
        return 0.95 * getPreco();
    }

}