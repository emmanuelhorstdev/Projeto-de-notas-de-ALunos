public class alunos {

    private String nome;
    private int matricula;
    private double[] notaFinal;

    public alunos(String nome, int matricula, int quantidadeDeProvas) {
        this.nome = nome;
        this.matricula = matricula;
        this.notaFinal = new double[quantidadeDeProvas];
    }

    public double[] getNotaFinal() {
        return notaFinal;
    }
    public double calcularMedia() {
        double soma = 0;
        for (double nota : notaFinal) {
            soma += nota;
        }
        return soma / notaFinal.length;
    }

    public void exibirDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Matrícula: " + matricula);

        System.out.println("Nota Final: ");
        for(double nota : notaFinal) {
            System.out.println(nota + " ");
        }
        System.out.println();

        System.out.println("Média: " + calcularMedia());
        System.out.println("----------------");

    }

}
