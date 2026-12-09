
package br.edu.ifpb.pweb.MedGame.pergunta;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/perguntas/consulta")
public class PerguntaConsultaController {

    private final PerguntaConsultaService consultaService;

    // Injeção de dependência pelo construtor
    public PerguntaConsultaController(
            PerguntaConsultaService consultaService) {
        this.consultaService = consultaService;
    }

    // Consultar todas as perguntas
    @GetMapping
    public ResponseEntity<List<Pergunta>> listarTodas() {
        return ResponseEntity.ok(consultaService.listAll());
    }

    // Consultar uma pergunta pelo ID
    @GetMapping("/{id}")
    public ResponseEntity<Pergunta> buscarPorId(
            @PathVariable Long id) {

        return consultaService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Consultar perguntas com limite de resultados
    @GetMapping("/limite")
    public ResponseEntity<List<Pergunta>> listarComLimite(
            @RequestParam(defaultValue = "10") int quantidade) {

        if (quantidade <= 0) {
            return ResponseEntity.badRequest().build();
        }

        return ResponseEntity.ok(
                consultaService.list(quantidade));
    }
}
