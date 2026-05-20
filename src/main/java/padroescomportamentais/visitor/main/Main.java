package padroescomportamentais.visitor.main;

import padroescomportamentais.visitor.model.*;
import padroescomportamentais.visitor.visitor.*;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Pessoa> pessoas = List.of(
                new Paciente("Carlos", 45, "Pneumonia"),
                new Medico("Fernanda", 39, 12000, "Cardiologia"),
                new Enfermeiro("Lucas", 31, 5000, "UTI")
        );

        Visitor relatorio = new RelatorioVisitor();
        Visitor folha = new FolhaPagamentoVisitor();
        Visitor permissao = new PermissaoVisitor();

        System.out.println("===== RELATÓRIOS =====");
        pessoas.forEach(p -> System.out.println(p.accept(relatorio)));

        System.out.println("\n===== FOLHA DE PAGAMENTO =====");
        pessoas.forEach(p -> System.out.println(p.accept(folha)));

        System.out.println("\n===== PERMISSÕES =====");
        pessoas.forEach(p -> System.out.println(p.accept(permissao)));
    }
}