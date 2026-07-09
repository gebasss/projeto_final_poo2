package br.edu.ifg.academico.resources;

import java.net.URI;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import br.edu.ifg.academico.entities.Aluno;
import br.edu.ifg.academico.services.AlunoService;

@RestController
@CrossOrigin("http://localhost:4200")
@RequestMapping(value = "/alunos")
public class AlunoResource {

    private final AlunoService servico;

    // Injeção via construtor — conforme exige a prova
    public AlunoResource(AlunoService servico) {
        this.servico = servico;
    }

    // GET /alunos → 200 OK + lista
    @GetMapping
    public ResponseEntity<List<Aluno>> findAll() {
        return ResponseEntity.ok().body(servico.findAll());
    }

    // GET /alunos/{id} → 200 OK + aluno, ou 404
    @GetMapping(value = "/{id}")
    public ResponseEntity<Aluno> findById(@PathVariable Integer id) {
        return ResponseEntity.ok().body(servico.findById(id));
    }

    // POST /alunos → 201 Created + header Location preenchido
    @PostMapping
    public ResponseEntity<Aluno> insert(@RequestBody Aluno a) {
        a = servico.insert(a);

        // Monta a URI do recurso criado: /sistema-academico/alunos/{id}
        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(a.getIdaluno())
                .toUri();

        return ResponseEntity.created(uri).body(a);
    }

    // PUT /alunos/{id} → 200 OK + aluno atualizado
    @PutMapping(value = "/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<Aluno> update(@PathVariable Integer id, @RequestBody Aluno a) {
        a = servico.update(id, a);
        return ResponseEntity.ok().body(a);
    }

    // DELETE /alunos/{id} → 204 No Content
    @DeleteMapping(value = "/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id) {
        servico.delete(id);
    }
}