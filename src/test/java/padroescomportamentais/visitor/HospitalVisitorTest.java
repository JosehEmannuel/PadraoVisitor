package padroescomportamentais.visitor;

import org.junit.jupiter.api.Test;
import padroescomportamentais.visitor.model.*;
import padroescomportamentais.visitor.visitor.*;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class HospitalVisitorTest {

    @Test
    void deveGerarRelatorioDoMedico() {
        Medico medico = new Medico("João", 40, 10000, "Neurologia");
        Visitor visitor = new RelatorioVisitor();

        String resultado = medico.accept(visitor);

        assertTrue(resultado.contains("Neurologia"));
    }

    @Test
    void deveCalcularFolhaPagamentoComBonusMedico() {
        Medico medico = new Medico("Maria", 38, 10000, "Pediatria");
        Visitor visitor = new FolhaPagamentoVisitor();

        String resultado = medico.accept(visitor);

        assertEquals("Folha Médico: R$ 12000.0", resultado);
    }

    @Test
    void deveCalcularFolhaPagamentoEnfermeiro() {
        Enfermeiro enfermeiro = new Enfermeiro("Pedro", 30, 5000, "UTI");
        Visitor visitor = new FolhaPagamentoVisitor();

        String resultado = enfermeiro.accept(visitor);

        assertEquals("Folha Enfermeiro: R$ 5500.0", resultado);
    }

    @Test
    void deveAplicarVisitorsEmListaCompleta() {

        List<Pessoa> pessoas = List.of(
                new Paciente("Ana", 22, "Gripe"),
                new Medico("Roberto", 50, 15000, "Ortopedia"),
                new Enfermeiro("Clara", 29, 6000, "Emergência")
        );

        Visitor visitor = new PermissaoVisitor();

        StringBuilder resultado = new StringBuilder();

        pessoas.forEach(p -> resultado.append(p.accept(visitor)).append("\n"));

        assertTrue(resultado.toString().contains("Acesso total"));
        assertTrue(resultado.toString().contains("Acesso parcial"));
        assertTrue(resultado.toString().contains("portal do paciente"));
    }
}