package br.edu.ifpb.pweb.MedGame.pergunta;

import java.net.URI;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@RestController
@RequestMapping("/perguntas")
@CrossOrigin(origins = "http://localhost:4200")
public class PerguntaGerenciamentoController {

    private final PerguntaGerenciamentoService gerenciamentoService;

    public PerguntaGerenciamentoController(PerguntaGerenciamentoService gerenciamentoService) {
        this.gerenciamentoService = gerenciamentoService;
    }

    // POST /perguntas - Cadastra uma nova pergunta
    @PostMapping("")
    public ResponseEntity<Pergunta> cadastrar(@RequestBody Pergunta novaPergunta) {
        Pergunta salva = this.gerenciamentoService.save(novaPergunta);

        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(salva.getId())
                .toUri();

        return ResponseEntity.created(location).body(salva);
    }

    // DELETE /perguntas/{id} - Remove uma pergunta por ID
    @DeleteMapping("/{id:\\d+}")
    public ResponseEntity<Pergunta> remover(@PathVariable Long id) {
        Pergunta removida = this.gerenciamentoService.remove(id);

        if (removida != null) {
            return ResponseEntity.ok(removida);
        }

        return ResponseEntity.notFound().build();
    }
}