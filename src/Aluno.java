public class Aluno {

    //Atributos privados
    private String nome;
    private double [] notas;

    //Construtor
    public Aluno(String nome, int quantidadeProvas){
        this.nome = nome;
        this.notas = new double[quantidadeProvas];
    }
    //Definir nota em uma posição
    public void setNotas(int index, double nota){
        this.notas[index] = nota;

    }
    //getter do nome
    public String getNome(){
        return nome;

    }
    //metoro para calcular media
    public double calcularMedia(){
        double soma = 0;

        for (double nota : notas){
            soma += nota;

        }

        return soma / notas.length;
    }
    public String verificarSituacao() {
        return calcularMedia() >= 7 ? "APROVADO " : "REPROVADO ";
    }

    //recebe o número do aluno
    public void exibirDados(int numeroAluno) {
        System.out.println("Aluno " + numeroAluno + ": " + nome);
        System.out.print("Notas: ");

        for (double nota : notas) {
            System.out.print(nota + " ");
        }

        System.out.printf("\nMédia: %.2f\n", calcularMedia());
        System.out.println("Situação: " + verificarSituacao());
        System.out.println("----------------------------");
    }
}