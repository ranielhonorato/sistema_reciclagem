package service;

import repository.EnderecoRepository;

public class EnderecoService {
    private final EnderecoRepository enderecoRepository = new EnderecoRepository();

    public void validarNomeRua(String nomeRua) {
        if (nomeRua.isBlank()) {
            throw new IllegalArgumentException("Erro: O nome da rua não pode ser vazio.");
        }
        String nomeRuaLimpo = nomeRua.trim();
        if (!nomeRuaLimpo.matches("[a-zA-z0-9 ]+")){
            throw new IllegalArgumentException("Erro: O nome da rua possui caracteres inválidos.");
        }
    }

    public void validarBairro(String bairro) {
        if (bairro.isBlank()) {
            throw new IllegalArgumentException("Erro: O nome do bairro não pode ser vazio.");
        }
        String bairroLimpo = bairro.trim();
        if (!bairroLimpo.matches("[a-zA-z0-9 ]+")){
            throw new IllegalArgumentException("Erro: O nome do bairro possui caracteres inválidos.");
        }
    }

    public void validarCep(String cep) {
        if (cep.isBlank()) {
            throw new IllegalArgumentException("Erro: O cep não pode ser vazio.");
        }
        String cepLimpo = cep.trim();
        if (!cepLimpo.matches("\\d{5}-?\\d{3}")){
            throw new IllegalArgumentException("CEP inválido, digite um cep com 8 digitos ex: 00000-000 ou 00000000.");
        }
    }
}

