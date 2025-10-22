public class Main {
    public static void main(String[] args) {
        // Produtos simples
        Produto mouse = new Produto("Mouse Gamer", 150.0, 10);
        Produto teclado = new Produto("Teclado Mecânico", 350.0, 5);
        Produto fone = new Produto("Headset Surround", 200.0, 8);

        // Combo (Composite)
        ComboProduto comboGamer = new ComboProduto("Kit Gamer");
        comboGamer.adicionarItem(mouse);
        comboGamer.adicionarItem(teclado);
        comboGamer.adicionarItem(fone);

        // Outro combo aninhado
        Produto cadeira = new Produto("Cadeira Ergonômica", 1200.0, 2);
        ComboProduto setupCompleto = new ComboProduto("Setup Completo");
        setupCompleto.adicionarItem(comboGamer);
        setupCompleto.adicionarItem(cadeira);

        // Cliente
        Cliente cliente = new Cliente("Bryan");
        cliente.adicionarAoCarrinho(comboGamer);
        cliente.adicionarAoCarrinho(cadeira);
        cliente.adicionarAoCarrinho(setupCompleto);

        // Exibir tudo
        cliente.exibirCarrinho();
    }
} 
