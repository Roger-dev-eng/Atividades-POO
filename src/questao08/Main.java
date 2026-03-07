package questao08;

public class Main {
    public static void main(String[] args) {
        Semaforo semaforo = new Semaforo("vermelho");
        Via via = new Via("Rua 10", 50);
        SensorPassagem sensorpassagem = new SensorPassagem(1, true);
        Veiculo veiculo = new Veiculo("A32FDGT", "ambulância");
        ControladorCentral contoladorcentral = new ControladorCentral(semaforo, via, sensorpassagem, veiculo);

        contoladorcentral.evento();
    }
}
