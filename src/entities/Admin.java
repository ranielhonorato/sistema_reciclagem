package entities;
public class Admin {
    private int idAdmin;
    private String nomeUsuario;
    private String senha;

    public Admin() {
    }

    public Admin(Integer idAdmin, String nomeUsuario, String senha) {
        this.idAdmin = idAdmin;
        this.nomeUsuario = nomeUsuario;
        this.senha = senha;
    }

    public Admin(String nomeUsuario, String senha) {
        this.nomeUsuario = nomeUsuario;
        this.senha = senha;
    }

    public Integer getIdAdmin() {
        return idAdmin;
    }

    public void setIdAdmin(int idAdmin) {
        this.idAdmin = idAdmin;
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