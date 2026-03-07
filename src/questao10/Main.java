package questao10;

public class Main {
    public static void main(String[] args) {
        Compra compra = new Compra(3200);
        Cliente cliente = new Cliente("VIP");
        Cupom cupom = new Cupom("CONSUMIDOR20", 1);
        ProcessadorVendas processadorVendas = new ProcessadorVendas(compra, cliente, cupom);

        processadorVendas.extrato();
    }
}
