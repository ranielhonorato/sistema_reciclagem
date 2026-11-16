package entities;

public class Usuario {
    protected int idUsuario;
    protected int idFuncionario;
    protected String nomeUsuario;
    protected String senha;

    public Usuario () {}

    
    public Usuario(int idFuncionario, String nomeUsuario, String senha) {
        this.idFuncionario = idFuncionario;
        this.nomeUsuario = nomeUsuario;
        this.senha = senha;        
    }

    public Usuario(int idUsuario, int idFuncionario, String nomeUsuario){
        this.idUsuario = idUsuario;
        this.idFuncionario = idFuncionario;
        this.nomeUsuario = nomeUsuario;
    }

    public Usuario(int idUsuario, int idFuncionario, String nomeUsuario, String senha) {
        this(idFuncionario, nomeUsuario, senha);
        this.idUsuario = idUsuario;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public int getIdFuncionario() {
        return idFuncionario;
    }

    public void setIdFuncionario(int idFuncionario) {
        this.idFuncionario = idFuncionario;
    }

    public String getNomeUsuario() {
        return nomeUsuario;
    }

    public void setNomeUsuario(String nomeUsuario) {
        this.nomeUsuario = nomeUsuario;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }
}
