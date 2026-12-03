package modelo;

public class Administrador extends Usuario{
   public Administrador(int id, String nomeCompleto, String login, String senha){
     //passando para o construtor da classe Usuario
     super(id, nomeCompleto, login, senha);
   }

   @Override
   public String getTipoPerfil(){
      return "Administrador";
   }
}