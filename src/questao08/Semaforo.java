package questao08;

public class Semaforo {
    String cor;
    
    public Semaforo(String cor) {
        this.cor = cor;
    }

    public void trocar() {
        if (cor == "vermelho") {
            cor = "verde";
        }
        else {
            cor = "vermelho";
        }
    }
}