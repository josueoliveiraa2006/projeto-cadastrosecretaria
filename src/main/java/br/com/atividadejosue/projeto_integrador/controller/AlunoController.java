package br.com.atividadejosue.projeto_integrador.controller;

import org.springframework.web.bind.annotation.*;
import br.com.atividadejosue.projeto_integrador.model.Aluno;
import br.com.atividadejosue.projeto_integrador.repository.AlunoRepository;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/alunos")
public class AlunoController {

    private final AlunoRepository alunoRepository;

    public AlunoController(AlunoRepository alunoRepository) {
        this.alunoRepository = alunoRepository;
    }

    // Listar todos os alunos
    @GetMapping
    public List<Aluno> listarAlunos() {
        return alunoRepository.findAll();
    }

    // Buscar um aluno pelo ID
    @GetMapping("/{id}")
    public Aluno buscarAluno(@PathVariable Integer id) {
        return alunoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Aluno não encontrado com id " + id));
    }

    // Criar um novo aluno
    @PostMapping
    public Aluno criarAluno(@RequestBody Aluno aluno) {
        return alunoRepository.save(aluno);
    }

    // Atualizar um aluno existente
    @PutMapping("/{id}")
    public Aluno atualizarAluno(@PathVariable Integer id, @RequestBody Aluno alunoAtualizado) {
        Aluno aluno = alunoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Aluno não encontrado com id " + id));

        aluno.setNome(alunoAtualizado.getNome());
        aluno.setIdade(alunoAtualizado.getIdade());
        aluno.setCurso(alunoAtualizado.getCurso());
        aluno.setEmail(alunoAtualizado.getEmail());

        return alunoRepository.save(aluno);
    }

    // Deletar um aluno
    @DeleteMapping("/{id}")
    public String deletarAluno(@PathVariable Integer id) {
        Aluno aluno = alunoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Aluno não encontrado com id " + id));

        alunoRepository.delete(aluno);
        return "Aluno com id " + id + " deletado com sucesso!";
    }
}
