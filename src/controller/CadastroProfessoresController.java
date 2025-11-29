package controller;

import interfaces.RepositorioPessoa;
import jdk.jshell.Snippet;
import model.pessoa.Pessoa;
import model.pessoa.Professor;

import java.util.Scanner;

public class CadastroProfessoresController {
    Scanner input = new Scanner(System.in);
    Pessoa prof;

    public void cadastrar(RepositorioPessoa pessoa){
        prof = new Professor();
        input.nextLine();
        System.out.print("Digite o nome: ");
        String nome =input.nextLine();
        prof.setNome(nome);
        System.out.print("Digite o CPF:");
        String cpf = input.next();
        prof.setCpf(cpf);
        System.out.print("Digite a idade: ");
        int idade = input.nextInt();
        prof.setIdade(idade);
        prof.setSalario(0.00);
        pessoa.inserir(prof);
    }

    public void procurarProfessor(RepositorioPessoa pessoa){
        System.out.print("Digite o CPF do professor: ");
        String cpf = input.next();
        System.out.println("Professor: " + pessoa.procurar(cpf));
    }

    public void listarProfessores(RepositorioPessoa pessoa){
        for (Pessoa professor: pessoa.listarTodos()){
            System.out.println("Professor: " + professor);
        }
    }

    public void editar(RepositorioPessoa pessoas){
        prof = new Professor();
        System.out.print("Digite o CPF: ");
        String cpf = input.next();
        input.nextLine();
        System.out.println("Digite as novas informações");
        System.out.print("Nome: ");
        String novoNome = input.nextLine();
        prof.setNome(novoNome);
        System.out.print("CPF: ");
        String novoCpf = input.next();
        prof.setCpf(novoCpf);
        System.out.print("idade: ");
        int novaIdade = input.nextInt();
        prof.setIdade(novaIdade);
        pessoas.atualizar(cpf, prof);
    }

    public void remover(RepositorioPessoa pessoa){
        System.out.print("Digite o CPF: ");
        String cpf = input.next();
        pessoa.remover(cpf);
        System.out.println("Professor removido com sucesso!");
    }
}
