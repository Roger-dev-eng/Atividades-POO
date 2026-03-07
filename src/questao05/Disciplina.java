package questao05;

public class Disciplina {
    double notaFinal;
    int presenca;

    public Disciplina(double notaFinal, int presenca) {
        this.notaFinal = notaFinal;
        this.presenca = presenca;
    }

    public void aprovacao() {
        if (notaFinal >= 7 && presenca >= 75) {
            System.out.println("Aluno(a) aprovado!");
        }
        else if (presenca < 75) {
            System.out.println("Aluno(a) reprovado por falta!");
        }
        else {
            System.out.println("Aluno(a) reprovado por nota!");
        }
    }
}