import java.util.ArrayList;
import java.util.List;

class Cliente {
    private String nome;
    private List<ProdutoComponente> carrinho = new ArrayList<>();

    public Cliente(String nome) {
        this.nome = nome;
    }

    public void adicionarAoCarrinho(ProdutoComponente produto) {
        carrinho.add(produto);
    }

    public void exibirCarrinho() {
        System.out.println("Carrinho de " + nome + ":");
        double total = 0;
        for (ProdutoComponente item : carrinho) {
            item.exibirInformacoes();
            total += item.getPreco();
        }
        System.out.println("Total da compra: R$" + total);
    }
}