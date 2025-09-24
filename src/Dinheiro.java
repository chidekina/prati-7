import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

enum Moeda {
    BRL("R$", "Real Brasileiro"),
    USD("$", "Dólar Americano");

    private final String simbolo;
    private final String nome;

    Moeda(String simbolo, String nome) {
        this.simbolo = simbolo;
        this.nome = nome;
    }

    public String getSimbolo() { return simbolo; }
}

final class Dinheiro {
    private final BigDecimal valor;
    private final Moeda moeda;

    public Dinheiro(BigDecimal valor, Moeda moeda) {
        if (valor == null || valor.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Valor deve ser positivo");
        }
        if (moeda == null) {
            throw new IllegalArgumentException("Moeda não pode ser nula");
        }

        this.valor = valor.setScale(2, RoundingMode.HALF_EVEN);
        this.moeda = moeda;
    }

    public BigDecimal getValor() { return valor; }
    public Moeda getMoeda() { return moeda; }

    public Dinheiro somar(Dinheiro outro) {
        if (!this.moeda.equals(outro.moeda)) {
            throw new IllegalArgumentException("Moedas diferentes");
        }
        return new Dinheiro(this.valor.add(outro.valor), this.moeda);
    }

    public Dinheiro subtrair(Dinheiro outro) {
        if (!this.moeda.equals(outro.moeda)) {
            throw new IllegalArgumentException("Moedas diferentes");
        }
        BigDecimal resultado = this.valor.subtract(outro.valor);
        if (resultado.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Resultado negativo");
        }
        return new Dinheiro(resultado, this.moeda);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Dinheiro dinheiro = (Dinheiro) obj;
        return valor.compareTo(dinheiro.valor) == 0 && moeda == dinheiro.moeda;
    }

    @Override
    public int hashCode() {
        return Objects.hash(valor, moeda);
    }

    @Override
    public String toString() {
        return moeda.getSimbolo() + " " + valor;
    }
}

final class ProdutoCarrinho {
    private final String id;
    private final String nome;
    private final Dinheiro preco;

    public ProdutoCarrinho(String id, String nome, Dinheiro preco) {
        this.id = id;
        this.nome = nome;
        this.preco = preco;
    }

    public String getId() { return id; }
    public String getNome() { return nome; }
    public Dinheiro getPreco() { return preco; }
}

final class ItemCarrinho {
    private final ProdutoCarrinho produto;
    private final int quantidade;
    private final Dinheiro subtotal;

    public ItemCarrinho(ProdutoCarrinho produto, int quantidade) {
        if (quantidade <= 0) {
            throw new IllegalArgumentException("Quantidade deve ser maior que zero");
        }

        this.produto = produto;
        this.quantidade = quantidade;
        this.subtotal = produto.getPreco().somar(produto.getPreco()); // Simplificado
    }

    public ProdutoCarrinho getProduto() { return produto; }
    public int getQuantidade() { return quantidade; }
    public Dinheiro getSubtotal() { return subtotal; }
}

final class Carrinho {
    private final List<ItemCarrinho> itens;
    private final Dinheiro total;

    public Carrinho() {
        this.itens = new ArrayList<>();
        this.total = new Dinheiro(BigDecimal.ZERO, Moeda.BRL);
    }

    private Carrinho(List<ItemCarrinho> itens) {
        this.itens = new ArrayList<>(itens);
        this.total = calcularTotal();
    }

    public Carrinho adicionarItem(ProdutoCarrinho produto, int quantidade) {
        List<ItemCarrinho> novosItens = new ArrayList<>(itens);
        novosItens.add(new ItemCarrinho(produto, quantidade));
        return new Carrinho(novosItens);
    }

    private Dinheiro calcularTotal() {
        if (itens.isEmpty()) {
            return new Dinheiro(BigDecimal.ZERO, Moeda.BRL);
        }

        Dinheiro total = itens.get(0).getSubtotal();
        for (int i = 1; i < itens.size(); i++) {
            total = total.somar(itens.get(i).getSubtotal());
        }
        return total;
    }

    public List<ItemCarrinho> getItens() {
        return new ArrayList<>(itens);
    }

    public Dinheiro getTotal() {
        return total;
    }
}