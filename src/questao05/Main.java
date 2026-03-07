package questao05;

public class Main {
    public static void main(String[] args) {
        Disciplina disciplina1 = new Disciplina(9.0, 70);
        disciplina1.aprovacao();

        Disciplina disciplina2 = new Disciplina(6.9, 75);
        disciplina2.aprovacao();

        Disciplina disciplina3 = new Disciplina(10, 100);
        disciplina3.aprovacao();
    }
}
