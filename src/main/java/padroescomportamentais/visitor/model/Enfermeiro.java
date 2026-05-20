package padroescomportamentais.visitor.model;

import padroescomportamentais.visitor.visitor.Visitor;

public class Enfermeiro extends Pessoa {

    private double salario;
    private String setor;

    public Enfermeiro(String nome, int idade, double salario, String setor) {
        super(nome, idade);
        this.salario = salario;
        this.setor = setor;
    }

    public double getSalario() {
        return salario;
    }

    public String getSetor() {
        return setor;
    }

    @Override
    public String accept(Visitor visitor) {
        return visitor.visit(this);
    }
}