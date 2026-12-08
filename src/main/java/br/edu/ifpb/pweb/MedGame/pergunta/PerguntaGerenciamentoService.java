package br.edu.ifpb.pweb.MedGame.pergunta;

import org.springframework.stereotype.Service;

@Service
public class PerguntaGerenciamentoService {

    
    private final PerguntaGerenciamentoRepository perguntaRepository;

    public PerguntaGerenciamentoService(PerguntaGerenciamentoRepository perguntaRepository){
        this.perguntaRepository = perguntaRepository;
    }

    public Pergunta save(Pergunta novaPergunta){
        novaPergunta.setId(null);
        return this.perguntaRepository.save(novaPergunta);
    }

    public Pergunta remove(Long id){
        Pergunta paraRemover = this.perguntaRepository.findById(id).orElse(null);
        this.perguntaRepository.deleteById(id);
        return paraRemover;
    }
}
