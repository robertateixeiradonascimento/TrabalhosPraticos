package modelo;

import java.util.List;
import java.util.ArrayList;
import excecoes.DadosInvalidosException;

public class Cliente extends Usuario{
    //atributos de cliente
    private String cpf;
    private String endereco;
    private List<Pedido> pedidos;
    private Carrinho carrinho;

    public Cliente(int id, String nomeCompleto, String login, String senha, String cpf,
    String endereco){
        //passando para o construtor da classe Usuario
        super(id, nomeCompleto, login, senha);
        this.cpf = cpf;
        this.endereco = endereco;
        this.pedidos = new ArrayList<>();
        this.carrinho = new Carrinho();
    }

    public void setCpf(String cpf){
        this.cpf = cpf;
    }
    public void setEndereco(String endereco){
        this.endereco = endereco;
    }

    public String getCpf(){
        return cpf;
    }
    public String getEndereco(){
        return endereco;
    }
    public List<Pedido> getPedidos(){
        return pedidos;
    }
    public Carrinho getCarrinho(){
        return carrinho;
    }

    public void adicionarPedido(Pedido pedido) throws DadosInvalidosException{
        if(pedido == null){
           throw new DadosInvalidosException("Pedido não pode ser nulo.");
        }
        this.pedidos.add(pedido);
    }
    @Override
    public String getTipoPerfil(){
      return "Cliente";
   }

}