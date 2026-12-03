package modelo;

public class PagamentoPix extends Pagamento{
    public PagamentoPix(double preco){
        super(preco);
    }
    //sobrescrita de calcularTotal: desconto de 5%
    @Override
    public double calcularTotal(){
        return 0.95 * getPreco();
    }

}