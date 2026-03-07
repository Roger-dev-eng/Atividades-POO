package questao10;

public class ProcessadorVendas {
    public Compra compra;
    public Cliente cliente;
    public Cupom cupom;

    public ProcessadorVendas(Compra compra, Cliente cliente, Cupom cupom) {
        this.compra = compra;
        this.cliente = cliente;
        this.cupom = cupom;
    }

    public void extrato() {
        System.out.println("Valor Original: "+compra.valor);

        if (cliente.tipo.equalsIgnoreCase("VIP")) {
            double descontoValor = compra.valor * 0.05;
            descontoValor += 20;
            compra.valor *= 0.95;
            cupom.descontoCupom(compra);
            cupom.descontoCupom(compra);

            System.out.println("Desconto Aplicado de 5% Cliente VIP e R$ 20,00: "+descontoValor);
        }
        else{
            double descontoValor = compra.valor - 20;
            cupom.descontoCupom(compra);

            System.out.println("Desconto Aplicado de R$ 20,00: "+descontoValor);
        }

        System.out.println("Valor Final a Pagar: "+compra.valor);
    }
}
