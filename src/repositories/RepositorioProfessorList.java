package repositories;

import interfaces.RepositorioPessoa;
import model.pessoa.Pessoa;

import java.util.ArrayList;
import java.util.List;

public class RepositorioProfessorList implements RepositorioPessoa {
    List<Pessoa> profesores;

    public RepositorioProfessorList(){
        profesores =  new ArrayList<Pessoa>();
    }

    @Override
    public void inserir(Pessoa pessoa) {
        profesores.add(pessoa);
    }

    @Override
    public Pessoa procurar(String cpf) {
        Pessoa pessoaProcurada = null;
        for (Pessoa p: profesores){
            if (p.getCpf().equals(cpf)){
                pessoaProcurada = p;
                break;
            }
        }
        return pessoaProcurada;
    }

    @Override
    public void remover(String cpf) {
        int posicao = -1;
        for (Pessoa p : profesores){
            if (p.getCpf().equals(cpf)){
                posicao = profesores.indexOf(p);
                break;
            }
        }
        if (posicao != -1){
            profesores.remove(posicao);
        }
    }

    @Override
    public void atualizar(String cpf, Pessoa pessoa) {
        int posicao = -1;
        for (Pessoa p: profesores){
            if (p.getCpf().equals(cpf)){
                posicao = profesores.indexOf(p);
                break;
            }
        }
        profesores.set(posicao, pessoa);
    }

    @Override
    public List<Pessoa> listarTodos() {
        return this.profesores;
    }
}
