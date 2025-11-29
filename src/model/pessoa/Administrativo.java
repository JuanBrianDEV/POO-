package model.pessoa;

public class Administrativo extends Pessoa{

    public Administrativo(String nome, String cpf, int idade, double salario){
        super(nome, cpf, idade, salario);
    }

    public Administrativo(double salario){
        super(salario);
    }

    public Administrativo(){
        super();
    }

    @Override
    public void calcularSalario(double valor){
        setSalario(valor);
    }
}
