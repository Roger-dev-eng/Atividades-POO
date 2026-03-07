package questao04;

public class ArCondicionado {
    int temperatura;

    public ArCondicionado(int temperatura) {
        this.temperatura = temperatura;
    }

    public void ajuste() {
        if (temperatura>28 || temperatura<16) {
            System.out.println("Temperatura inválida! Escolha uma entre 16-28°C para preservar a integridade interna.");
        }
    }
}
