package questao08;

public class ControladorCentral {
    public Semaforo semaforo;
    public Via via;
    public SensorPassagem sensorpassagem;
    public Veiculo veiculo;

    public ControladorCentral(Semaforo semaforo, Via via, SensorPassagem sensorpassagem, Veiculo veiculo) {
        this.semaforo = semaforo;
        this.via = via;
        this.sensorpassagem = sensorpassagem;
        this.veiculo = veiculo;
    }

    public void evento() {
        if (sensorpassagem.estaAtivado && veiculo.tipo.equalsIgnoreCase("ambulância") && semaforo.cor.equalsIgnoreCase("vermelho")) {
            semaforo.trocar();

            System.out.println("Prioridade detectada para "+ veiculo.placa+ " na "+via.nome+". Sinal alterado para Verde.");
        }
    }
}
