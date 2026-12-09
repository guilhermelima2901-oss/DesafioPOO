import Aluno.Aluno;

import java.util.Scanner;

public class ExerOrientacaoAObjeto {
    public static void main(String[] args) {


        Scanner scanner = new Scanner(System.in);
        System.out.println("Quantos alunos deseja cadastrar ?");
        int quantidadeAlunos = scanner.nextInt();

        while (quantidadeAlunos <= 0){
            System.out.println("Quantidade inválidade! Digite novamente: ");
            quantidadeAlunos = scanner.nextInt();
        }

        Aluno[] aluno = new Aluno[quantidadeAlunos];

        for (int i = 0; i < quantidadeAlunos;i++) {

            scanner.nextLine();

            System.out.println("Digite o nome do aluno: ");
            String nomeAluno = scanner.nextLine();

            System.out.println("Quantas notas o aluno terá:");
            int quantidadeDeNotas = scanner.nextInt();

            while (quantidadeDeNotas <= 0) {
                System.out.println("Quantidade inválidade! Digite novamente: ");
                quantidadeDeNotas = scanner.nextInt();
            }


            aluno[i] = new Aluno(nomeAluno, quantidadeDeNotas);

            for (int j = 0; j < aluno[i].getNotasAlunos().length; j++) {

                System.out.println("Digite a nota " + (j + 1) + ":");
                double nota = scanner.nextDouble();

                while (nota < 0 || nota > 10) {
                    System.out.println("Nota inválida! Digite uma nota entre 0 e 10: ");
                    nota = scanner.nextDouble();
                }
                aluno[i].getNotasAlunos()[j] = nota;

            }
        }

            for (int i = 0; i < quantidadeAlunos; i++){

                System.out.println("\n=============  DADOS DO ALUNO ==============");

                System.out.println("Nome: " + aluno[i].getNome()+"\n");

                double somaNotas = 0;

                for (int j = 0; j < aluno[i].getNotasAlunos().length; j++) {

                    double nota = aluno[i].getNotasAlunos()[j];

                    System.out.println("Nota " + (j + 1) + ": " + aluno[i].getNotasAlunos()[j]);

                    somaNotas += nota;

                }
                double media = somaNotas / aluno[i].getNotasAlunos().length;

                System.out.println("Média final: " + media);
            }
            scanner.close();
    }
}
