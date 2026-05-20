package padroescomportamentais.visitor.visitor;

import padroescomportamentais.visitor.model.*;

public class RelatorioVisitor implements Visitor {

    @Override
    public String visit(Paciente paciente) {
        return "Paciente: " + paciente.getNome() +
                " | Diagnóstico: " + paciente.getDiagnostico();
    }

    @Override
    public String visit(Medico medico) {
        return "Médico: " + medico.getNome() +
                " | Especialidade: " + medico.getEspecialidade();
    }

    @Override
    public String visit(Enfermeiro enfermeiro) {
        return "Enfermeiro: " + enfermeiro.getNome() +
                " | Setor: " + enfermeiro.getSetor();
    }
}