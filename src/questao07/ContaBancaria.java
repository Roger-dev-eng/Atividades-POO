package questao07;

public class ContaBancaria {
    double saldo;
    double saque;

    public ContaBancaria(double saldo, double saque) {
        this.saldo = saldo;
        this.saque = saque;
    }

    public void sacar() {
        saldo = saldo - saque;
        if (saldo < 0) {
            System.out.println("Saldo insuficiente.");
        }
        else {
            System.out.println("Saque feito com sucesso.");
        }
    }
}