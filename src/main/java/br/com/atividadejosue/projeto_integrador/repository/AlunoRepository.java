package br.com.atividadejosue.projeto_integrador.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import br.com.atividadejosue.projeto_integrador.model.Aluno;

public interface AlunoRepository extends JpaRepository<Aluno, Integer> {
}
