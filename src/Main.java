import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc =new Scanner(System.in);

        System.out.println("Digite a quantidade de provas do ano: ");
        int quantidadeDeProvas = sc.nextInt();

        System.out.println("Digite a quantidade de Alunos: ");
        int quantidadeDeAlunos = sc.nextInt();
        sc.nextLine();

        alunos[] alunos = new alunos[quantidadeDeAlunos];

        for (int i = 0; i < quantidadeDeAlunos; i++) {
            System.out.println("\nCadastro do Aluno " + (i + 1));

            System.out.println("nome: ");
            String nome = sc.nextLine();

            System.out.println("Matricula: ");
            int matricula = sc.nextInt();

            alunos[i] = new alunos(nome, matricula, quantidadeDeProvas);

            for (int j = 0; j < quantidadeDeProvas; j++) {
                double nota;

                do {
                    System.out.println("Digite a nota " + (j + 1) + ": ");
                    nota = sc.nextDouble();

                    if (nota < 0 || nota > 10) {
                        System.out.println("Nota invalida! Digite um valor entre 0 e 10.");
                    }
                } while (nota < 0 || nota > 10);

                alunos[i].getNotaFinal()[j] = nota;
            }
            sc.nextLine();
        }
        System.out.println("\n===== RESULTADO FINAL =======");
        for (alunos aluno : alunos) {
            aluno.exibirDados();
        }
        sc.close();
    }
}
