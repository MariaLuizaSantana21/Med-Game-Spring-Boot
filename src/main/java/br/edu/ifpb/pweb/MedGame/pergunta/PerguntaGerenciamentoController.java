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
    private final PerguntaGerenciamentoService perguntaService;

    public PerguntaGerenciamentoController(PerguntaGerenciamentoService perguntaService){
        this.perguntaService = perguntaService;
    }

    @PostMapping("")
    public ResponseEntity<Pergunta> criar(@RequestBody Pergunta novaPergunta){
        Pergunta perguntaSalva = this.perguntaService.save(novaPergunta);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
           .path("/{id}").buildAndExpand(perguntaSalva.getId()).toUri();

        return ResponseEntity.created(location).body(perguntaSalva);
    }

    @DeleteMapping("/{id:\\d+}")
    public ResponseEntity<Pergunta> remover(@PathVariable Long id){
        Pergunta perguntaRemovida = this.perguntaService.remove(id);
        return perguntaRemovida !=null
        ? ResponseEntity.noContent().build()
        : ResponseEntity.notFound().build();
    }

}
