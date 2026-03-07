package questao09;

public class Estoque {
    int quantidadeAtual;
    int localizacaoCorredor;

    public Estoque(int quantidadeAtual, int localizacaoCorredor) {
        this.quantidadeAtual = quantidadeAtual;
        this.localizacaoCorredor = localizacaoCorredor;
    }

    public void reduzirEstoque(int qtd) {
        if (qtd <= quantidadeAtual) {
            quantidadeAtual -= qtd;
        }
        else {
            System.out.println("Quantidade insuficiente no estoque.");
        }
    }

    public void adicionarEstoque(int qtd) {
        quantidadeAtual += qtd;
    }
}
