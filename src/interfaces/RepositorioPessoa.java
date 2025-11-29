package interfaces;

import model.pessoa.Pessoa;

import java.util.List;

public interface RepositorioPessoa {
    void inserir(Pessoa pessoa);
    Pessoa procurar(String cpf);
    void remover(String cpf);
    void atualizar(String cpf, Pessoa pessoa);
    List<Pessoa> listarTodos();
}
