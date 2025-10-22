class Produto implements ProdutoComponente {
    private String nome;
    private double preco;
    private int estoque;

    public Produto(String nome, double preco, int estoque) {
        this.nome = nome;
        this.preco = preco;
        this.estoque = estoque;
    }

    @Override
    public double getPreco() {
        return preco;
    }

    @Override
    public void exibirInformacoes() {
        System.out.println("Produto: " + nome + " | Preço: R$" + preco + " | Estoque: " + estoque);
    }
}


        