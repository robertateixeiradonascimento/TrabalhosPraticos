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
    //funcao que so e implementada nas classes que herdam de pagamento
    public abstract double calcularTotal();
}