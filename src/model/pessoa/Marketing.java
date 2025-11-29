package model.pessoa;

public class Marketing extends Pessoa{
    private int alunosMatriculados;
    private final double BONUS = 100.00;

    public Marketing(String nome, String cpf, int idade, double salario){
        super(nome, cpf, idade, salario);
    }

    public Marketing(double salario){
        super(salario);
    }

    public Marketing(){

    }

    public void setAlunosMatriculados(int alunosMatriculados) {
        this.alunosMatriculados = alunosMatriculados;
    }

    @Override
    public void calcularSalario(double valor){
        if(alunosMatriculados > 50){
            setSalario(valor + BONUS);
        } else {
            setSalario(valor);
        }
    }
}
