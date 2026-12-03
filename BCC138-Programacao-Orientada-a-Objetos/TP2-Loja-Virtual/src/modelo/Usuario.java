package modelo;

public abstract class Usuario{
    private int id;
    private String nomeCompleto;
    private String login;
    private String senha;

    public Usuario(int id, String nomeCompleto, String login, String senha){
        this.id = id;
        this.nomeCompleto = nomeCompleto;
        this.login = login;
        this.senha = senha;
    }

    public void setID(int id){
        this.id = id;
    }
    public void setNomeCompleto(String nomeCompleto){
        this.nomeCompleto = nomeCompleto;
    }
    public void setLogin(String login){
        this.login = login;
    }
    public void setSenha(String senha){
        this.senha = senha;
    }

    public int getID(){
        return id;
    }
    public String getNomeCompleto(){
        return nomeCompleto;
    }
    public String getLogin(){
        return login;
    }
    public String getSenha(){
        return senha;
    }

    public boolean autenticacao(String email, String senha){
        return (login.equals(email) && this.senha.equals(senha));
    }
    //metodo que sera implementados nas classes que herdam de Usuario
    public abstract String getTipoPerfil();

}