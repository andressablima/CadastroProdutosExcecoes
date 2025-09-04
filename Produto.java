// Produto
public class Produto {
    private String nome;
    private double preco;
    private int quantidade;

    public Produto(String nome, double preco, int quantidade)
            throws NomeInvalidoException, PrecoInvalidoException, QuantidadeInvalidaException {


        if (nome == null || nome.trim().isEmpty()) {
            throw new NomeInvalidoException("Nome do produto não pode ser vazio ou nulo.");
        }


        if (preco <= 0) {
            throw new PrecoInvalidoException("Preço do produto deve ser um número positivo.");
        }


        if (quantidade < 0) {
            throw new QuantidadeInvalidaException("Quantidade em estoque não pode ser negativa.");
        }

        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    @Override
    public String toString() {
        return "Produto: " + nome + " | Preço: R$" + String.format("%.2f", preco) + " | Quantidade: " + quantidade;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public int getQuantidade() {
        return quantidade;
    }
}