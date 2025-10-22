import java.util.ArrayList;
import java.util.List;

class ComboProduto implements ProdutoComponente {
    private String nome;
    private List<ProdutoComponente> itens = new ArrayList<>();

    public ComboProduto(String nome) {
        this.nome = nome;
    }

    public void adicionarItem(ProdutoComponente item) {
        itens.add(item);
    }

    public void removerItem(ProdutoComponente item) {
        itens.remove(item);
    }

    @Override
    public double getPreco() {
        double total = 0;
        for (ProdutoComponente item : itens) {
            total += item.getPreco();
        }
        return total * 0.9;
    }

    @Override
    public void exibirInformacoes() {
        System.out.println("Combo: " + nome + " (desconto 10%)");
        for (ProdutoComponente item : itens) {
            item.exibirInformacoes();
        }
        System.out.println("Preço total do combo: R$" + getPreco());
        System.out.println("--------------------------------------");
    }
} 