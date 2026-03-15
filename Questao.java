/*
Crie a classe Questao com os atributos: numero, enunciado e valor (float).
Adicione construtores, getters/setters e toString().
 */
public class Questao {
    private int numero;
    private String enunciado;
    private float valor;

    //construtor vazio
    public Questao(){

    }
    //construtor inteiro
    public Questao(int numero, String enunciado, int valor){
        this.numero = numero;
        this.enunciado = enunciado;
        this.valor = valor;
    }
    //numero
    public int getNumero(){
        return numero;
    }
    public void setNumero(int numero){
        this.numero = numero;
    }
    //enunciado
    public String getEnunciado(){
        return enunciado;
    }
    public void setEnunciado(String enunciado){
        this.enunciado = enunciado;
    }
    //valor
    public float getValor(){
        return valor;
    }
    public void setValor(float valor){
        this.valor=valor;
    }
    //toString
    public String toString(){
        return  "Questão "+this.numero+": "
                +this.enunciado+"\n"+
                "Valor: "+this.valor;
    }
}
// numero, enunciado e valor (float).
