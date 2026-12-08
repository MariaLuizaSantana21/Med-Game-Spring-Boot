package br.edu.ifpb.pweb.MedGame.pergunta;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/perguntas")
@CrossOrigin(origins = "http://localhost:4200")
public class PerguntaGerenciamentoController {
    
    private final PerguntaGerenciamentoService gerenciamentoService;

    // Injeção de dependência pelo construtor
    public PerguntaGerenciamentoController(PerguntaGerenciamentoService gerenciamentoService) {
        this.gerenciamentoService = gerenciamentoService;
    }

    // POST /perguntas -> Cadastra uma nova pergunta
    @PostMapping("")
    public ResponseEntity<Pergunta> cadastrar(@RequestBody Pergunta novaPergunta) {
        Pergunta salva = this.gerenciamentoService.save(novaPergunta);
        
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(salva.getId())
                .toUri();
                
        return ResponseEntity.created(location).body(salva); // HTTP 201 Created + Header Location
    }

    // DELETE /perguntas/{id} -> Remove uma pergunta por ID
    @DeleteMapping("/{id:\\d+}")
    public ResponseEntity<Pergunta> remover(@PathVariable Long id) {
        Pergunta removida = this.gerenciamentoService.remove(id);
        
        if (removida != null) {
            return ResponseEntity.ok(removida); // HTTP 200 OK com os dados do item removido
        }
        return ResponseEntity.notFound().build(); // HTTP 404 Not Found se o ID não for encontrado
    }
}
