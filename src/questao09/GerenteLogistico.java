package questao09;

public class GerenteLogistico {
    public Estoque estoque;
    public Fornecedor fornecedor;
    public Produto produto;

    public GerenteLogistico(Estoque estoque, Fornecedor fornecedor, Produto produto) {
        this.estoque = estoque;
        this.fornecedor = fornecedor;
        this.produto = produto;
    }

    public void venda(int qtd) {
        estoque.reduzirEstoque(qtd);
        if (estoque.quantidadeAtual <= produto.pontoCritico) {
            PedidoCompra pedidocompra = new PedidoCompra(1, "Pendente");
            pedidocompra.status = "Enviado";

            System.out.println("Estoque Crítipo detectado para "+produto.nome+". Gerando Pedido de Compra com o fornecedor "+fornecedor.nomeEmpresa+". Status: Enviado.");
            fornecedor.enviarProdutos(20);
        }
    }
}
