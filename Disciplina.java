import java.util.ArrayList;

/*
A classe Disciplina será o nosso "Todo" principal.

Atributos: id, nome, professor (String) e dois ArrayLists: um para Aluno e outro para Avaliacao.

Regras de Relacionamento:

Agregação: Implemente void matricularAluno(Aluno a). O aluno existe fora da disciplina e é apenas vinculado a ela.

Composição: Implemente void criarAvaliacao(int id, String nome). A avaliação nasce dentro da disciplina.
 */

import java.util.ArrayList;

public class Disciplina {
    private int id;
    private String nome;
    private String professor;

    private ArrayList<Aluno> alunos;
    private ArrayList<Avaliacao> avaliacoes;

    public Disciplina(){
        this.alunos = new ArrayList<>();
        this.avaliacoes = new ArrayList<>();
    }
    public Disciplina(int id, String nome, String professor){
        this.id = id;
        this.nome = nome;
        this.professor = professor;

        this.alunos = new ArrayList<>();
        this.avaliacoes = new ArrayList<>();
    }
    public void matricularAluno(Aluno a){
        alunos.add(a);
    }
    public Avaliacao criarAvaliacao(int id, String nome){
        Avaliacao av = new Avaliacao(id, nome);
        avaliacoes.add(av);
        return av;
    }

    @Override
    public String toString(){
        return "Disciplina{" +
                "id=" + this.id +
                "\nnome = " + this.nome +
                "\nprofessor = " + this.professor +
                "\nalunos = " + this.alunos +
                "\navaliacoes =" + this.avaliacoes +
                '}';
    }
}
