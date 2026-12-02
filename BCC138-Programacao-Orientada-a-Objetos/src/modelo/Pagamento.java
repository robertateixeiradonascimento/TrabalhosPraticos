package modelo;

public abstract class Pagamento{
    private double preco;

    public Pagamento(double preco){
        this.preco = preco;
    } 
    public void setPreco(double preco){
        this.preco = preco;
    }
    public double getPreco(){
        return preco;
    }
    public abstract double calcularTotal();
}