package view;


import controller.CadastroProfessoresController;
import interfaces.RepositorioPessoa;
import model.pessoa.Administrativo;
import model.pessoa.Marketing;
import model.pessoa.Professor;
import model.pessoa.Pessoa;
import repositories.RepositorioProfessorList;

import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        CadastroProfessoresController profControler = new CadastroProfessoresController();
        RepositorioPessoa professores = new RepositorioProfessorList();
        String continua;
        int op;

        do{
            MenuPrincipal.menu();
            op = input.nextInt();

            switch (op){
                case 1: profControler.cadastrar(professores);   break;
                case 2: profControler.procurarProfessor(professores);   break;
                case 3: profControler.listarProfessores(professores);   break;
                case 4: profControler.editar(professores);  break;
                case 5: profControler.remover(professores); break;
                case 6: System.exit(0);
                default:
                    System.out.println("Opção inválida. Tente novamente!");
            }
            System.out.print("Deseja continuar?: ");
            continua = input.next();
        } while (continua.equalsIgnoreCase("sim"));
    }
}
