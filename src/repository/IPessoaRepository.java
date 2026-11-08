package repository;

import java.util.List;

public interface IPessoaRepository<T> {

    void salvar(T pessoa);

    boolean deletarPorId(Integer id);

    T buscarPorId(Integer id);

    List<T> listar();
}