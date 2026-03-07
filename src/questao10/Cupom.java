package questao10;

public class Cupom {
    String codigo;
    int usosRestantes;

    public Cupom(String codigo, int usosRestantes) {
        this.codigo = codigo;
        this.usosRestantes = usosRestantes;
    }

    public void descontoCupom(Compra compra) {
        if (this.usosRestantes > 0) {
            compra.valor -= 20;
            this.usosRestantes -=1;
        }
        else {
            System.out.println("O limite de uso do cupom foi atingido. ");
        }
    }
}
