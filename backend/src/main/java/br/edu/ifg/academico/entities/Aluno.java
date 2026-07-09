package br.edu.ifg.academico.entities;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

@Entity
public class Aluno implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idaluno;

    private String nome;
    private String sexo;
    private Date dt_nasc;

    // ─────────────────────────────────────────────────────
    // @JsonIgnore → evita loop infinito na serialização JSON.
    // Sem isso: Aluno → lista de Cursos → lista de Alunos → ...
    // @ManyToMany mappedBy → lado INVERSO do relacionamento.
    // O dono é Curso (tem o @JoinTable).
    // ─────────────────────────────────────────────────────
    @JsonIgnore
    @ManyToMany(mappedBy = "alunos")
    private List<Curso> cursos = new ArrayList<>();

    public Aluno() {}

    public Aluno(Integer idaluno, String nome, String sexo, Date dt_nasc) {
        this.idaluno  = idaluno;
        this.nome     = nome;
        this.sexo     = sexo;
        this.dt_nasc  = dt_nasc;
    }

    public Integer getIdaluno()                  { return idaluno; }
    public void    setIdaluno(Integer idaluno)   { this.idaluno = idaluno; }

    public String  getNome()                     { return nome; }
    public void    setNome(String nome)          { this.nome = nome; }

    public String  getSexo()                     { return sexo; }
    public void    setSexo(String sexo)          { this.sexo = sexo; }

    public Date    getDt_nasc()                  { return dt_nasc; }
    public void    setDt_nasc(Date dt_nasc)      { this.dt_nasc = dt_nasc; }

    public List<Curso> getCursos()               { return cursos; }

    @Override
    public int hashCode()                        { return Objects.hash(idaluno); }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null) return false;
        if (getClass() != obj.getClass()) return false;
        Aluno other = (Aluno) obj;
        return Objects.equals(idaluno, other.idaluno);
    }

    @Override
    public String toString() {
        return "Aluno [idaluno=" + idaluno + ", nome=" + nome + ", sexo=" + sexo + "]";
    }
}