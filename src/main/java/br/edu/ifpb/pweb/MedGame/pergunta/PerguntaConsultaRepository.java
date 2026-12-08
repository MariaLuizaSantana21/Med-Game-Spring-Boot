package br.edu.ifpb.pweb.MedGame.pergunta;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PerguntaConsultaRepository extends JpaRepository<Pergunta, Long> {
    // Herda automaticamente do JpaRepository os métodos de consulta:
    // - findAll()         -> Lista todas as perguntas do banco
    // - findById(Long id) -> Localiza uma pergunta específica pelo ID
}