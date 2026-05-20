package padroescomportamentais.visitor.visitor;

import padroescomportamentais.visitor.model.*;

public class FolhaPagamentoVisitor implements Visitor {

    @Override
    public String visit(Paciente paciente) {
        return "Paciente não possui folha salarial.";
    }

    @Override
    public String visit(Medico medico) {
        double bonus = medico.getSalario() * 0.20;
        double total = medico.getSalario() + bonus;

        return "Folha Médico: R$ " + total;
    }

    @Override
    public String visit(Enfermeiro enfermeiro) {
        double adicional = enfermeiro.getSalario() * 0.10;
        double total = enfermeiro.getSalario() + adicional;

        return "Folha Enfermeiro: R$ " + total;
    }
}