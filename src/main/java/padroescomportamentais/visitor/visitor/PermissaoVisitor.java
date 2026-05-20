package padroescomportamentais.visitor.visitor;

import padroescomportamentais.visitor.model.*;

public class PermissaoVisitor implements Visitor {

    @Override
    public String visit(Paciente paciente) {
        return "Permissão limitada ao portal do paciente.";
    }

    @Override
    public String visit(Medico medico) {
        return "Acesso total ao sistema hospitalar.";
    }

    @Override
    public String visit(Enfermeiro enfermeiro) {
        return "Acesso parcial aos prontuários.";
    }
}