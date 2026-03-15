import java.util.ArrayList;
public class Avaliacao {

    private int id;
    private String nome;
    private ArrayList<Questao> questoes;

    public Avaliacao(int id, String nome){
        this.id = id;
        this.nome = nome;
        this.questoes = new ArrayList<>();

    }
    public void adicionarQuestao(int numero, String enunciado, int valor){
        Questao q = new Questao(id, enunciado, valor);
        questoes.add(q);
    }
}
