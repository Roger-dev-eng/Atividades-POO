package questao09;

public class Fornecedor {
    String nomeEmpresa;
    int tempoEntregaDias;

    public Fornecedor(String nomeEmpresa, int tempoEntregaDias) {
        this.nomeEmpresa = nomeEmpresa;
        this.tempoEntregaDias = tempoEntregaDias;
    }

    public void enviarProdutos(int qtd) {
        System.out.println(qtd+ " produtos enviados.");
    }
}
