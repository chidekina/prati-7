class DescontoInvalidoException extends Exception {
    public DescontoInvalidoException(String mensagem) {
        super(mensagem);
    }
}

public class Produto {
    private String nome;
    private float preco;
    private int quantidadeEmEstoque;

    public Produto(String nome, float preco, int quantidadeEmEstoque) {
        setNome(nome);
        setPreco(preco);
        setQuantidadeEmEstoque(quantidadeEmEstoque);
    }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome não pode ser nulo ou vazio");
        }
        this.nome = nome;
    }

    public void setPreco(float preco) {
        if (preco < 0) {
            throw new IllegalArgumentException("Preço não pode ser negativo");
        }
        this.preco = preco;
    }

    public void setQuantidadeEmEstoque(int quantidadeEmEstoque) {
        if (quantidadeEmEstoque < 0) {
            throw new IllegalArgumentException("Quantidade em estoque não pode ser negativo");
        }
        this.quantidadeEmEstoque = quantidadeEmEstoque;
    }

    public String getNome() {
        return nome;
    }

    public float getPreco() {
        return preco;
    }

    public int getQuantidadeEmEstoque() {
        return quantidadeEmEstoque;
    }

    @Override
    public String toString() {
        return String.format("Produto{nome='%s', preco=R$ %.2f, quantidadeEmEstoque=%d}",
                nome, preco, quantidadeEmEstoque);
    }

    public void aplicarDesconto(double porcentagem) throws DescontoInvalidoException {
        if (porcentagem < 0 || porcentagem > 50) {
            throw new DescontoInvalidoException(
                    String.format("Desconto deve estar entre 0%% e 50%%. Valor informado: %.2f%%", porcentagem)
            );
        }

        float precoAntes = this.preco;
        float valorDesconto = (float) (precoAntes * porcentagem / 100);
        this.preco = precoAntes - valorDesconto;

        System.out.printf("Produto: %s%n", this.nome);
        System.out.printf("Preço antes: R$ %.2f → Preço depois: R$ %.2f%n", precoAntes, this.preco);
        System.out.printf("Desconto: %.2f%% (R$ %.2f economizados)%n", porcentagem, valorDesconto);
    }
}
