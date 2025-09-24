class VelocidadeInvalidaException extends Exception {
    public VelocidadeInvalidaException(String mensagem) {
        super(mensagem);
    }
}

class OperacaoInvalidaException extends Exception {
    public OperacaoInvalidaException(String mensagem) {
        super(mensagem);
    }
}

interface IMeioTransporte {
    void acelerar() throws VelocidadeInvalidaException, OperacaoInvalidaException;
    void frear() throws VelocidadeInvalidaException, OperacaoInvalidaException;
    double getVelocidadeAtual();
    String getNome();
}

class Carro implements IMeioTransporte {
    private String nome;
    private double velocidadeAtual;
    private final double velocidadeMaxima = 180.0;
    private final double incrementoAceleracao = 20.0;
    private final double decrementoFreio = 25.0;
    private boolean ligado = false;

    public Carro(String nome) {
        this.nome = nome;
        this.velocidadeAtual = 0.0;
    }

    public void ligar() {
        this.ligado = true;
        System.out.printf("%s: Motor ligado!%n", nome);
    }

    @Override
    public void acelerar() throws VelocidadeInvalidaException, OperacaoInvalidaException {
        if (!ligado) {
            throw new OperacaoInvalidaException(nome + ": Carro precisa estar ligado para acelerar!");
        }

        double novaVelocidade = velocidadeAtual + incrementoAceleracao;
        if (novaVelocidade > velocidadeMaxima) {
            throw new VelocidadeInvalidaException(String.format(
                    "%s: Velocidade máxima atingida! (%.1f km/h)", nome, velocidadeMaxima));
        }

        velocidadeAtual = novaVelocidade;
        System.out.printf("%s: Acelerou para %.1f km/h%n", nome, velocidadeAtual);
    }

    @Override
    public void frear() throws VelocidadeInvalidaException {
        if (velocidadeAtual == 0) {
            throw new VelocidadeInvalidaException(nome + ": Já está parado!");
        }

        velocidadeAtual = Math.max(0, velocidadeAtual - decrementoFreio);
        System.out.printf("%s: Freou para %.1f km/h%n", nome, velocidadeAtual);
    }

    @Override
    public double getVelocidadeAtual() {
        return velocidadeAtual;
    }

    @Override
    public String getNome() {
        return nome;
    }
}

class Bicicleta implements IMeioTransporte {
    private String nome;
    private double velocidadeAtual;
    private final double velocidadeMaxima = 45.0;
    private final double incrementoAceleracao = 8.0;
    private final double decrementoFreio = 12.0;
    private int nivelCansaco = 0;

    public Bicicleta(String nome) {
        this.nome = nome;
        this.velocidadeAtual = 0.0;
    }

    @Override
    public void acelerar() throws VelocidadeInvalidaException, OperacaoInvalidaException {
        if (nivelCansaco >= 10) {
            throw new OperacaoInvalidaException(nome + ": Ciclista muito cansado para acelerar!");
        }

        double novaVelocidade = velocidadeAtual + incrementoAceleracao;
        if (novaVelocidade > velocidadeMaxima) {
            throw new VelocidadeInvalidaException(String.format(
                    "%s: Velocidade máxima atingida! (%.1f km/h)", nome, velocidadeMaxima));
        }

        velocidadeAtual = novaVelocidade;
        nivelCansaco++;
        System.out.printf("%s: Pedalou para %.1f km/h (Cansaço: %d/10)%n",
                nome, velocidadeAtual, nivelCansaco);
    }

    @Override
    public void frear() throws VelocidadeInvalidaException {
        if (velocidadeAtual == 0) {
            throw new VelocidadeInvalidaException(nome + ": Já está parado!");
        }

        velocidadeAtual = Math.max(0, velocidadeAtual - decrementoFreio);
        nivelCansaco = Math.max(0, nivelCansaco - 1);
        System.out.printf("%s: Freou para %.1f km/h%n", nome, velocidadeAtual);
    }

    @Override
    public double getVelocidadeAtual() {
        return velocidadeAtual;
    }

    @Override
    public String getNome() {
        return nome;
    }
}