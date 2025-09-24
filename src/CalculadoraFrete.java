import java.math.BigDecimal;

class FreteInvalidoException extends RuntimeException {
    public FreteInvalidoException(String mensagem) {
        super(mensagem);
    }
}

@FunctionalInterface
interface CalculadoraFrete {
    BigDecimal calcular(PedidoFrete pedido) throws FreteInvalidoException;

    static CalculadoraFrete freteGratisAcimaDe(BigDecimal valorMinimo) {
        return pedido -> pedido.getValorTotal().compareTo(valorMinimo) >= 0 ?
                BigDecimal.ZERO : new BigDecimal("15.00");
    }

    static CalculadoraFrete freteFixo(BigDecimal valor) {
        return pedido -> valor;
    }
}

class Sedex implements CalculadoraFrete {
    @Override
    public BigDecimal calcular(PedidoFrete pedido) throws FreteInvalidoException {
        String cep = pedido.getCepDestino();
        if (cep == null || cep.length() != 8) {
            throw new FreteInvalidoException("CEP inválido");
        }

        BigDecimal tarifaBase = new BigDecimal("15.50");
        BigDecimal peso = pedido.getPesoTotal();

        if (peso.compareTo(new BigDecimal("30")) > 0) {
            throw new FreteInvalidoException("SEDEX não aceita acima de 30kg");
        }

        return peso.compareTo(new BigDecimal("5")) > 0 ?
                tarifaBase.multiply(new BigDecimal("1.3")) : tarifaBase;
    }

    @Override
    public String toString() {
        return "SEDEX (1-2 dias)";
    }
}

class Pac implements CalculadoraFrete {
    @Override
    public BigDecimal calcular(PedidoFrete pedido) throws FreteInvalidoException {
        String cep = pedido.getCepDestino();
        if (cep == null || cep.length() != 8) {
            throw new FreteInvalidoException("CEP inválido");
        }

        BigDecimal tarifaBase = new BigDecimal("8.90");
        BigDecimal valorPedido = pedido.getValorTotal();

        return valorPedido.compareTo(new BigDecimal("200")) >= 0 ?
                tarifaBase.multiply(new BigDecimal("0.9")) : tarifaBase;
    }

    @Override
    public String toString() {
        return "PAC (3-8 dias)";
    }
}

class RetiradaNaLoja implements CalculadoraFrete {
    @Override
    public BigDecimal calcular(PedidoFrete pedido) {
        return BigDecimal.ZERO;
    }

    @Override
    public String toString() {
        return "Retirada na Loja (Grátis)";
    }
}

class PedidoFrete {
    private final String id;
    private final String cepDestino;
    private final BigDecimal valorTotal;
    private final BigDecimal pesoTotal;
    private CalculadoraFrete calculadoraFrete;

    public PedidoFrete(String id, String cepDestino, BigDecimal valorTotal, BigDecimal pesoTotal) {
        this.id = id;
        this.cepDestino = cepDestino;
        this.valorTotal = valorTotal;
        this.pesoTotal = pesoTotal;
        this.calculadoraFrete = new Pac();
    }

    public void setCalculadoraFrete(CalculadoraFrete calculadora) {
        this.calculadoraFrete = calculadora;
    }

    public BigDecimal calcularFrete() {
        return calculadoraFrete.calcular(this);
    }

    public String getId() { return id; }
    public String getCepDestino() { return cepDestino; }
    public BigDecimal getValorTotal() { return valorTotal; }
    public BigDecimal getPesoTotal() { return pesoTotal; }
}