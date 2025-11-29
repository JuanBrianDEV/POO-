package model.pessoa;

public class Professor extends Pessoa{
    private double horasTrabalhadas;

    public Professor(String nome, String cpf, int idade, double salario){
        super(nome, cpf, idade, salario);
    }

    public Professor(double salario){
        super(salario);
    }

    public Professor(){
        super();
    }

    public double getHorasTrabalhadas(){
        return horasTrabalhadas;
    }

    public void baterPonto(String hrEntrada, String hrSaida, String justificativa){
        int horaFim = Integer.parseInt(hrSaida.substring(0,2));
        int hrInicio = Integer.parseInt(hrEntrada.substring(0,2));
        horasTrabalhadas = horaFim - hrInicio;
    }

    @Override
    public void calcularSalario(double valor){
        setSalario(valor * getHorasTrabalhadas());
    }

}
