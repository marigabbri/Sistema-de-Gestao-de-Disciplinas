/*
Crie a classe Aluno com os atributos id,nome, ra)registro academico) e curso.
Adicione construtorres, getter/setter e toString
 */
public class Aluno {
    private int id;
    private String nome;
    private int ra;
    private String curso;

    //construtor vazio
    public Aluno(){

    }
    //construtor cheio
    public Aluno(int id, String nome, int ra, String curso){
        this.id = id;
        this.nome = nome;
        this.ra = ra;
        this.curso = curso;
    }
    //id
    public int getId(){
        return id;
    }
    public void setId(int id){
        this.id = id;
    }
    //nome
    public String getNome(){
        return nome;
    }
    public void setNome(String nome){
        this.nome = nome;
    }
    //ra
    public int getRa(){
        return ra;
    }
    public void setRa(int ra){
        this.ra = ra;
    }
    //curso
    public String getCurso(){
        return curso;
    }
    public void setCurso(String curso){
        this.curso = curso;
    }

    //toString
    public String toString() {
        return "Aluno{\n" +
                "id=" + this.id +
                "\n nome=" + this.nome +
                "\nra=" + this.ra +// ele vai puxar a classe cliente (com id, nome e td mais) mas vai chamar o toString do cliente
                "\ncurso: "+this.curso+
                '}';
    }
    //atributos id,nome, ra)registro academico) e curso.
}