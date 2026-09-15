package service;

import entities.Cliente;

public class ClienteService {

    public String validarFormulario(Cliente cliente) {

        if (cliente.getNome() == null || cliente.getNome().trim().isEmpty()) {
            throw new IllegalArgumentException("O nome não pode estar vazio! ");
        }

        if (cliente.getCpf() == null || cliente.getCpf().trim().isEmpty()) {
            throw new IllegalArgumentException("O cpf não pode estar vazio!");
        }

        if (cliente.getEndereco() == null || cliente.getEndereco().trim().isEmpty()) {
            throw new IllegalArgumentException("O endereço não pode estar vazio!");
        }

        return "Cadastro concluído";
    }

}
