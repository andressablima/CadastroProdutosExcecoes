//Principal
public class Principal {
    public static void main(String[] args) {
        CadastroProdutos cadastro = new CadastroProdutos();

        System.out.println("=== SISTEMA DE CADASTRO DE PRODUTOS ===");
        System.out.println("Testando o sistema com dados válidos e inválidos:\n");

        System.out.println("Teste 1 - Produto válido:");
        cadastro.adicionarProduto("Celular", 1500.00, 10);

        System.out.println("\nTeste 2 - Nome vazio:");
        cadastro.adicionarProduto("", 249.99, 15);

        System.out.println("\nTeste 3 - Nome nulo:");
        cadastro.adicionarProduto(null, 199.99, 5);

        System.out.println("\nTeste 4 - Preço negativo:");
        cadastro.adicionarProduto("Fone Bluetooth", -55.90, 20);

        System.out.println("\nTeste 5 - Preço zero:");
        cadastro.adicionarProduto("Mouse", 0.0, 8);

        System.out.println("\nTeste 6 - Quantidade negativa:");
        cadastro.adicionarProduto("Teclado", 150.0, -3);


        System.out.println("\nTeste 7 - Produtos válidos adicionais:");
        cadastro.adicionarProduto("Notebook", 2500.50, 5);
        cadastro.adicionarProduto("Monitor", 899.99, 12);


        System.out.println("\nTeste 8 - Nome com apenas espaços:");
        cadastro.adicionarProduto("   ", 100.0, 1);


        cadastro.listarProdutos();

        System.out.println("=== RESUMO DOS TESTES ===");
        System.out.println("Total de produtos cadastrados com sucesso: " + cadastro.getTotalProdutos());
        System.out.println("Sistema testado com tratamento de exceções implementado!");
    }
}