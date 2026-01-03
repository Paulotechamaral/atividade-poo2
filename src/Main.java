import java.util.Scanner;


public class Main {
    static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Quantos alunos deseja informar?");
        int quantidadeAlunos = sc.nextInt();

        System.out.println("Quantas provas por aluno?");
        int quantidadeProvas = sc.nextInt();

        //vetor de alunos
        Aluno[] alunos = new Aluno[quantidadeAlunos];
        //cadastro de alunos
        for (int i = 0; i < quantidadeAlunos; i++){
            sc.hasNextLine();

            System.out.println("Digite o nome do aluno " + (i + 1) + ": ");
            String nome = sc.nextLine();

            alunos[i] = new Aluno(nome, quantidadeProvas);
            //preenchendo notas
            for (int j = 0; j < quantidadeProvas; j++){
                double nota;

                do {
                    System.out.println("Digite a nota" + (j + 1) + ("(0 a 10): "));
                    nota = sc.nextDouble();

                    if (nota < 0 || nota > 10){
                        System.out.println("Nota Invalida! Digite um valor entre 0 a 10");
                    }
                }while (nota < 0 || nota > 10);

                alunos[i].setNotas(j, nota);

                }

            }
        //exibição dos dados
        System.out.println("\nRESULTADO FINAL");

        for (int i = 0; i < alunos.length; i++) {
            alunos[i].exibirDados(i + 1);
        }

        sc.close();


    }
}
