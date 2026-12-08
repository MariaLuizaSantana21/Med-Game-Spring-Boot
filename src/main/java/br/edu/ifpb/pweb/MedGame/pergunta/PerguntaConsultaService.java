package br.edu.ifpb.pweb.MedGame.pergunta;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service // Registra a classe como um Bean gerenciado pelo Spring Framework
public class PerguntaConsultaService {

    private final PerguntaConsultaRepository consultaRepository;

    // Injeção de dependência do repositório de consulta pelo construtor
    public PerguntaConsultaService(PerguntaConsultaRepository consultaRepository) {
        this.consultaRepository = consultaRepository;
    }

    // Retorna a lista completa de perguntas cadastradas
    public List<Pergunta> listAll() {
        return this.consultaRepository.findAll();
    }

    // Retorna a lista de perguntas respeitando um limite informado
    public List<Pergunta> list(int limit) {
        return this.consultaRepository.findAll().stream()
                .limit(limit)
                .toList();
    }

    // Busca uma pergunta específica pelo ID
    public Optional<Pergunta> findById(Long id) {
        return this.consultaRepository.findById(id);
    }
}