package padroescomportamentais.visitor.model;

import padroescomportamentais.visitor.visitor.Visitor;

public class Paciente extends Pessoa {

    private String diagnostico;

    public Paciente(String nome, int idade, String diagnostico) {
        super(nome, idade);
        this.diagnostico = diagnostico;
    }

    public String getDiagnostico() {
        return diagnostico;
    }

    @Override
    public String accept(Visitor visitor) {
        return visitor.visit(this);
    }
}