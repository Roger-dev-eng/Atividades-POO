package questao09;

public class Main {
    public static void main(String[] args) {
    Produto produto = new Produto("Processador", 12.3, 10);
    Estoque estoque = new Estoque(15, 5);
    Fornecedor fornecedor = new Fornecedor("NeyTransportes", 5);

    GerenteLogistico gerente = new GerenteLogistico(estoque, fornecedor, produto);
    gerente.venda(7);
    }
}
