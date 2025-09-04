// CadastroProdutos
import java.util.ArrayList;
import java.util.List;

public class CadastroProdutos {
    private List<Produto> produtos;

    public CadastroProdutos() {
        produtos = new ArrayList<>();
    }

    public void adicionarProduto(String nome, double preco, int quantidade) {
        try {
            Produto produto = new Produto(nome, preco, quantidade);
            produtos.add(produto);
            System.out.println("✓ Produto adicionado com sucesso: " + produto);
        } catch (NomeInvalidoException e) {
            System.err.println("✗ Erro - Nome inválido: " + e.getMessage());
        } catch (PrecoInvalidoException e) {
            System.err.println("✗ Erro - Preço inválido: " + e.getMessage());
        } catch (QuantidadeInvalidaException e) {
            System.err.println("✗ Erro - Quantidade inválida: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("✗ Erro inesperado: " + e.getMessage());
        }
    }

    public void listarProdutos() {
        System.out.println("\n=== LISTA DE PRODUTOS CADASTRADOS ===");
        if (produtos.isEmpty()) {
            System.out.println("Nenhum produto cadastrado.");
        } else {
            System.out.println("Total de produtos: " + produtos.size());
            for (int i = 0; i < produtos.size(); i++) {
                System.out.println((i + 1) + ". " + produtos.get(i));
            }
        }
        System.out.println("=====================================\n");
    }

    public int getTotalProdutos() {
        return produtos.size();
    }
}