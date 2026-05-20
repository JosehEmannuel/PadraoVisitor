package padroescomportamentais.visitor.visitor;

import padroescomportamentais.visitor.model.*;

public interface Visitor {
    String visit(Paciente paciente);
    String visit(Medico medico);
    String visit(Enfermeiro enfermeiro);
}