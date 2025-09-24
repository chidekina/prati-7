import java.math.BigDecimal;

class PagamentoInvalidoException extends Exception {
    public PagamentoInvalidoException(String mensagem) {
        super(mensagem);
    }
}

abstract class FormaPagamento {
    protected String identificacao;
    protected String titular;

    public FormaPagamento(String identificacao, String titular) {
        this.identificacao = identificacao;
        this.titular = titular;
    }

    public abstract boolean validarPagamento() throws PagamentoInvalidoException;

    public final String processarPagamento(BigDecimal valor) throws PagamentoInvalidoException {
        if (valor == null || valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new PagamentoInvalidoException("Valor deve ser positivo");
        }

        if (!validarPagamento()) {
            throw new PagamentoInvalidoException("Falha na validação");
        }

        return executarTransacao(valor);
    }

    protected abstract String executarTransacao(BigDecimal valor);
    public abstract String getTipo();
}

class CartaoCredito extends FormaPagamento {
    private String cvv;
    private String bandeira;

    public CartaoCredito(String numeroCartao, String titular, String cvv, String bandeira) {
        super(numeroCartao, titular);
        this.cvv = cvv;
        this.bandeira = bandeira;
    }

    @Override
    public boolean validarPagamento() throws PagamentoInvalidoException {
        if (!cvv.matches("\\d{3,4}")) {
            throw new PagamentoInvalidoException("CVV inválido");
        }
        return true;
    }

    @Override
    protected String executarTransacao(BigDecimal valor) {
        return String.format("💳 Pagamento aprovado no cartão %s\nValor: R$ %s",
                bandeira, valor);
    }

    @Override
    public String getTipo() {
        return "Cartão de Crédito " + bandeira;
    }
}

class Pix extends FormaPagamento {
    public Pix(String chavePix, String titular) {
        super(chavePix, titular);
    }

    @Override
    public boolean validarPagamento() throws PagamentoInvalidoException {
        if (identificacao == null || identificacao.trim().isEmpty()) {
            throw new PagamentoInvalidoException("Chave PIX inválida");
        }
        return true;
    }

    @Override
    protected String executarTransacao(BigDecimal valor) {
        return String.format("⚡ PIX realizado com sucesso\nValor: R$ %s", valor);
    }

    @Override
    public String getTipo() {
        return "PIX";
    }
}