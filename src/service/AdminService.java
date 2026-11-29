package service;

import entities.Admin;
import java.sql.Connection;
import repository.AdminRepository;

public class AdminService {
    private final AdminRepository adminRepository;

    public AdminService() {
        this.adminRepository = new AdminRepository();
    }

    public AdminService(AdminRepository adminRepository) {
        this.adminRepository = adminRepository;
    }

    public Integer getIdAdmin(Admin admin) {
        return admin.getIdAdmin();
    }

    public String getNomeUsuario(Admin admin) {
        return admin.getNomeUsuario();
    }

    public String getSenha(Admin admin) {
        return admin.getSenha();
    }

    public int cadastrar(Connection conn, Admin admin) {
        return adminRepository.cadastrar(conn, admin);
    }

    public Admin getAdminPorID(int idAdmin) {
        return adminRepository.getAdminPorID(idAdmin);
    }

    public Admin getAdminPorNome(String nomeUsuario) {
        return adminRepository.getAdminPorNome(nomeUsuario);
    }

    public boolean deletarAdmin(int idAdmin) {
        return adminRepository.deletarAdmin(idAdmin);
    }

    public boolean editarCampo(int idAdmin, String coluna, Object valor) {
        return adminRepository.editarCampo(idAdmin, coluna, valor);
    }

    public boolean verificarLogin(String nomeUsuario, String senha) {
        return adminRepository.verificarLogin(nomeUsuario, senha);
    }
}
