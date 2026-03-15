public class TestaAcademico {
    /*
    Instancie 2 objetos Aluno (eles devem ser independentes).

Instancie um objeto Disciplina (ex: "Programação Orientada a Objetos").

Agregação: Matricule os alunos criados na disciplina.

Composição: Crie uma avaliação chamada "Prova Semestral" dentro da disciplina.

Composição aninhada: Dentro da avaliação criada, adicione 3 questões usando o método específico.

Imprima o toString() da disciplina para visualizar toda a árvore de objetos.
     */
    public static void main(String[] args){
         Aluno a1 = new Aluno(1,"Aluno",001,"Psicologia");
         Aluno a2 = new Aluno(2,"Isabela",002, "Engenharia de Produção");

         Disciplina d = new Disciplina(1, "Psicologia","Rafaela");

         d.matricularAluno(a1);
         d.matricularAluno(a2);
         d.criarAvaliacao(1,"Prova Semestral");
         Avaliacao av = d.criarAvaliacao(1, "Prova Semestral");
         av.adicionarQuestao(1,"O que é encapsulamento?",1);
         av.adicionarQuestao(2,"Qual a diferença de agregação e composição?",1);
         av.adicionarQuestao(3,"Para que serve o get e o set?",1);
         System.out.println(d.toString());
         System.out.println(d.toString());
    }
}
