package entities;

import java.time.LocalDate;
import java.util.List;

public class PessoaFisica extends Pessoa {
    private LocalDate dataNascimento;
    private String cpf;

    public PessoaFisica() {
    }

    public PessoaFisica(String nome, LocalDate dataNascimento, String cpf, Telefone telefone, String email, Endereco endereco) {
        super(nome, telefone, email, endereco);
        this.dataNascimento = dataNascimento;
        this.cpf = cpf;
    }

    public PessoaFisica(Integer id,String nome, LocalDate dataNascimento, String cpf, Telefone telefone, String email, Endereco endereco) {
        super(id,nome, telefone, email, endereco);
        this.dataNascimento = dataNascimento;
        this.cpf = cpf;
    }

    public PessoaFisica(Integer id,String nome, LocalDate dataNascimento, String cpf, List<Telefone> listaTelefone, String email, Endereco endereco) {
        super(id,nome, listaTelefone, email, endereco);
        this.dataNascimento = dataNascimento;
        this.cpf = cpf;
    }

    public String getCpf() {
        return cpf;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    @Override
    public String toString() {
        return String.format("ID: %d | Nome: %s | CPF: %s | Data nasc: %s | E-mail: %s | Telefone %s | Endereço %s",
                getIdPessoa(), getNome(), cpf, dataNascimento, getEmail(), getListaTelefones(), getEndereco());
    }

}

