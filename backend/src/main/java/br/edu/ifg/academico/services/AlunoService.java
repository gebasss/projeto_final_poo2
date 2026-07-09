package br.edu.ifg.academico.services;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import br.edu.ifg.academico.entities.Aluno;
import br.edu.ifg.academico.repositories.AlunoRepository;

// ─────────────────────────────────────────────────────────
// A prova pede injeção via CONSTRUTOR — diferente do
// CursoService que usa @Autowired no campo.
// Ambos funcionam, mas construtor é a forma mais recomendada.
// ─────────────────────────────────────────────────────────
@Service
public class AlunoService {

    private final AlunoRepository alunoRep;

    // Injeção via construtor — o Spring injeta automaticamente
    public AlunoService(AlunoRepository alunoRep) {
        this.alunoRep = alunoRep;
    }

    public List<Aluno> findAll() {
        return alunoRep.findAll();
    }

    public Aluno findById(Integer id) {
        return alunoRep.findById(id)
                       .orElseThrow(
                           () -> new ResponseStatusException(HttpStatus.NOT_FOUND)
                       );
    }

    public Aluno insert(Aluno a) {
        return alunoRep.save(a);
    }

    public Aluno update(Integer id, Aluno alunoAlt) {
        return alunoRep.findById(id).map(
                    alunoDB -> {
                        alunoDB.setNome(alunoAlt.getNome());
                        alunoDB.setSexo(alunoAlt.getSexo());
                        alunoDB.setDt_nasc(alunoAlt.getDt_nasc());
                        return alunoRep.save(alunoDB);
                    }
               )
               .orElseThrow(
                   () -> new ResponseStatusException(HttpStatus.NOT_FOUND)
               );
    }

    public void delete(Integer id) {
        alunoRep.deleteById(id);
    }
}