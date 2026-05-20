package padroescomportamentais.visitor.model;

import padroescomportamentais.visitor.visitor.Visitor;

public class Medico extends Pessoa {

    private double salario;
    private String especialidade;

    public Medico(String nome, int idade, double salario, String especialidade) {
        super(nome, idade);
        this.salario = salario;
        this.especialidade = especialidade;
    }

    public double getSalario() {
        return salario;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    @Override
    public String accept(Visitor visitor) {
        return visitor.visit(this);
    }
}