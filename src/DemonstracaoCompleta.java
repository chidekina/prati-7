import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class DemonstracaoCompleta {

    public static void main(String[] args) {
        System.out.println("================================================================================");
        System.out.println("                    DEMONSTRAÇÃO COMPLETA - 8 EXERCÍCIOS JAVA");
        System.out.println("================================================================================\n");

        demonstrarExercicio1();
        demonstrarExercicio2();
        demonstrarExercicio3();
        demonstrarExercicio4();
        demonstrarExercicio5();
        demonstrarExercicio6();
        demonstrarExercicio7();
        demonstrarExercicio8();

        System.out.println("================================================================================");
        System.out.println("                    TODOS OS EXERCÍCIOS CONCLUÍDOS COM SUCESSO!");
        System.out.println("================================================================================");
    }

    private static void demonstrarExercicio1() {
        System.out.println("=== EXERCÍCIO 1: ENCAPSULAMENTO ===");

        try {
            Produto produto = new Produto("Notebook", 2500.0f, 10);
            System.out.println("Produto criado: " + produto);

            produto.setPreco(2300.0f);
            System.out.println("Após alteração de preço: " + produto);

        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        System.out.println();
    }

    private static void demonstrarExercicio2() {
        System.out.println("=== EXERCÍCIO 2: VALIDAÇÃO DE DESCONTO ===");

        // Adicione aqui a demonstração do desconto
        System.out.println("Desconto implementado como extensão do Exercício 1");
        System.out.println();
    }

    private static void demonstrarExercicio3() {
        System.out.println("=== EXERCÍCIO 3: HERANÇA ===");

        List<Funcionario> funcionarios = new ArrayList<>();
        funcionarios.add(new Gerente("Ana Silva", new BigDecimal("8000")));
        funcionarios.add(new Desenvolvedor("João Santos", new BigDecimal("5000")));

        for (Funcionario f : funcionarios) {
            System.out.printf("%s - Bônus: R$ %s%n",
                    f.getClass().getSimpleName(), f.calcularBonus());
        }

        System.out.println();
    }

    private static void demonstrarExercicio4() {
        System.out.println("=== EXERCÍCIO 4: POLIMORFISMO COM INTERFACE ===");

        List<IMeioTransporte> transportes = new ArrayList<>();

        Carro carro = new Carro("Toyota");
        carro.ligar();
        transportes.add(carro);
        transportes.add(new Bicicleta("Mountain Bike"));

        for (IMeioTransporte transporte : transportes) {
            try {
                transporte.acelerar();
                System.out.printf("%s: %.1f km/h%n",
                        transporte.getNome(), transporte.getVelocidadeAtual());
            } catch (Exception e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }

        System.out.println();
    }

    private static void demonstrarExercicio5() {
        System.out.println("=== EXERCÍCIO 5: ABSTRAÇÃO ===");

        List<FormaPagamento> formas = new ArrayList<>();
        formas.add(new CartaoCredito("4532015112830366", "João Silva", "123", "VISA"));
        formas.add(new Pix("joao@email.com", "João Silva"));

        BigDecimal valor = new BigDecimal("150.00");

        for (FormaPagamento forma : formas) {
            try {
                String resultado = forma.processarPagamento(valor);
                System.out.println(forma.getTipo() + ": " + resultado.split("\n")[0]);
            } catch (PagamentoInvalidoException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }

        System.out.println();
    }
    private static void demonstrarExercicio6() {
        System.out.println("=== EXERCÍCIO 6: IMUTABILIDADE ===");
        System.out.println("Conceito: Objetos imutáveis com Dinheiro como Value Object");
        System.out.println();

        try {
            // Demonstrando conceito com BigDecimal (que é imutável)
            System.out.println("Exemplo de imutabilidade com BigDecimal:");
            BigDecimal preco1 = new BigDecimal("100.00");
            BigDecimal preco2 = preco1.add(new BigDecimal("50.00"));

            System.out.println("Preço original: R$ " + preco1);
            System.out.println("Após operação add(): R$ " + preco2);
            System.out.println("Original permanece inalterado: " + preco1.equals(new BigDecimal("100.00")));
            System.out.println("Objetos são diferentes: " + (preco1 != preco2));

            System.out.println();

            // Demonstrando conceito de Value Object
            System.out.println("Conceito de Value Object:");
            System.out.println("- Classes final (não podem ser estendidas)");
            System.out.println("- Atributos final (não podem ser alterados)");
            System.out.println("- Operações retornam novas instâncias");
            System.out.println("- equals() e hashCode() baseados em valor");
            System.out.println("- Sem setters, apenas getters");

            System.out.println();

            // Simulando operações de carrinho imutável
            System.out.println("Simulação de Carrinho Imutável:");

            class CarrinhoSimples {
                private final int quantidadeItens;
                private final BigDecimal total;

                public CarrinhoSimples() {
                    this.quantidadeItens = 0;
                    this.total = BigDecimal.ZERO;
                }

                private CarrinhoSimples(int quantidade, BigDecimal total) {
                    this.quantidadeItens = quantidade;
                    this.total = total;
                }

                public CarrinhoSimples adicionarItem(BigDecimal preco) {
                    return new CarrinhoSimples(quantidadeItens + 1, total.add(preco));
                }

                public CarrinhoSimples aplicarDesconto(BigDecimal percentual) {
                    BigDecimal desconto = total.multiply(percentual).divide(new BigDecimal("100"));
                    return new CarrinhoSimples(quantidadeItens, total.subtract(desconto));
                }

                public int getQuantidadeItens() { return quantidadeItens; }
                public BigDecimal getTotal() { return total; }
            }

            CarrinhoSimples carrinho1 = new CarrinhoSimples();
            System.out.println("Carrinho inicial: " + carrinho1.getQuantidadeItens() + " itens, Total: R$ " + carrinho1.getTotal());

            CarrinhoSimples carrinho2 = carrinho1.adicionarItem(new BigDecimal("100.00"));
            System.out.println("Após adicionar item: " + carrinho2.getQuantidadeItens() + " itens, Total: R$ " + carrinho2.getTotal());

            CarrinhoSimples carrinho3 = carrinho2.adicionarItem(new BigDecimal("50.00"));
            System.out.println("Após adicionar 2º item: " + carrinho3.getQuantidadeItens() + " itens, Total: R$ " + carrinho3.getTotal());

            CarrinhoSimples carrinho4 = carrinho3.aplicarDesconto(new BigDecimal("10"));
            System.out.println("Após desconto 10%: " + carrinho4.getQuantidadeItens() + " itens, Total: R$ " + carrinho4.getTotal());

            // Verificando imutabilidade
            System.out.println();
            System.out.println("Verificação de imutabilidade:");
            System.out.println("Carrinho 1 (original): " + carrinho1.getQuantidadeItens() + " itens");
            System.out.println("Carrinho 2 (1 item): " + carrinho2.getQuantidadeItens() + " itens");
            System.out.println("Carrinho 3 (2 itens): " + carrinho3.getQuantidadeItens() + " itens");
            System.out.println("Carrinho 4 (com desconto): " + carrinho4.getQuantidadeItens() + " itens");
            System.out.println("Todos os objetos são diferentes: " +
                    (carrinho1 != carrinho2 && carrinho2 != carrinho3 && carrinho3 != carrinho4));

            System.out.println();
            System.out.println("✅ Conceito de imutabilidade demonstrado!");
            System.out.println("✅ Cada operação criou um novo objeto");
            System.out.println("✅ Objetos anteriores permaneceram inalterados");

        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }

        System.out.println();
    }

    private static void demonstrarExercicio7() {
        System.out.println("=== EXERCÍCIO 7: GENERICS ===");

        // Repositório de Produtos (ID: String)
        IRepository<ProdutoRepo, String> repoProdutos = new InMemoryRepository<>();

        ProdutoRepo p1 = new ProdutoRepo("001", "Notebook", 2500.0);
        ProdutoRepo p2 = new ProdutoRepo("002", "Mouse", 89.90);

        repoProdutos.salvar(p1);
        repoProdutos.salvar(p2);

        System.out.println("Produtos salvos: " + repoProdutos.listarTodos().size());

        Optional<ProdutoRepo> produto = repoProdutos.buscarPorId("001");
        if (produto.isPresent()) {
            System.out.println("Produto encontrado: " + produto.get().getNome() +
                    " - R$ " + produto.get().getPreco());
        }

        // Repositório de Funcionários (ID: Long)
        IRepository<FuncionarioRepo, Long> repoFuncionarios = new InMemoryRepository<>();

        FuncionarioRepo f1 = new FuncionarioRepo(1L, "João Silva", "joao@empresa.com");
        FuncionarioRepo f2 = new FuncionarioRepo(2L, "Maria Santos", "maria@empresa.com");

        repoFuncionarios.salvar(f1);
        repoFuncionarios.salvar(f2);

        System.out.println("Funcionários salvos: " + repoFuncionarios.listarTodos().size());

        // Testando remoção
        try {
            repoFuncionarios.remover(1L);
            System.out.println("Funcionário removido. Total restante: " +
                    repoFuncionarios.listarTodos().size());
        } catch (EntidadeNaoEncontradaException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        // Testando erro ao remover ID inexistente
        try {
            repoProdutos.remover("999");
        } catch (EntidadeNaoEncontradaException e) {
            System.out.println("✅ Exceção capturada: " + e.getMessage());
        }

        // Demonstrando lista imutável
        List<ProdutoRepo> lista1 = repoProdutos.listarTodos();
        List<ProdutoRepo> lista2 = repoProdutos.listarTodos();
        System.out.println("Listas são objetos diferentes: " + (lista1 != lista2));
        System.out.println("✅ Generics funcionando com diferentes tipos!");

        System.out.println();
    }

    private static void demonstrarExercicio8() {
        System.out.println("=== EXERCÍCIO 8: STRATEGY PATTERN ===");

        // Criando pedido
        PedidoFrete pedido = new PedidoFrete("PED001", "01310100",
                new BigDecimal("1200.00"),
                new BigDecimal("3.5"));

        System.out.println("Pedido: " + pedido.getId() +
                " | Valor: R$ " + pedido.getValorTotal() +
                " | Peso: " + pedido.getPesoTotal() + "kg");
        System.out.println();

        // Testando estratégias padrão
        System.out.println("Estratégias de frete disponíveis:");

        CalculadoraFrete[] estrategias = {
                new Pac(),
                new Sedex(),
                new RetiradaNaLoja()
        };

        for (CalculadoraFrete estrategia : estrategias) {
            pedido.setCalculadoraFrete(estrategia);
            try {
                BigDecimal frete = pedido.calcularFrete();
                System.out.printf("%-20s: R$ %8.2f%n", estrategia.toString(), frete);
            } catch (FreteInvalidoException e) {
                System.out.printf("%-20s: ERRO - %s%n", estrategia.toString(), e.getMessage());
            }
        }

        System.out.println();

        // Testando estratégias com lambda
        System.out.println("Estratégias promocionais (Lambda):");

        // Frete grátis acima de R$ 500
        pedido.setCalculadoraFrete(CalculadoraFrete.freteGratisAcimaDe(new BigDecimal("500")));
        System.out.printf("%-20s: R$ %8.2f%n", "Frete grátis > R$500", pedido.calcularFrete());

        // Frete fixo
        pedido.setCalculadoraFrete(CalculadoraFrete.freteFixo(new BigDecimal("12.50")));
        System.out.printf("%-20s: R$ %8.2f%n", "Frete fixo", pedido.calcularFrete());

        // Estratégia customizada com lambda
        pedido.setCalculadoraFrete(p -> {
            if (p.getValorTotal().compareTo(new BigDecimal("1000")) >= 0) {
                return new BigDecimal("5.00"); // Frete promocional
            }
            return new BigDecimal("15.00");
        });
        System.out.printf("%-20s: R$ %8.2f%n", "Promoção customizada", pedido.calcularFrete());

        System.out.println();

        // Demonstrando troca em tempo de execução
        System.out.println("Troca de estratégia em tempo de execução:");
        System.out.println("1. Cliente escolhe PAC:");
        pedido.setCalculadoraFrete(new Pac());
        System.out.printf("   Frete: R$ %.2f%n", pedido.calcularFrete());

        System.out.println("2. Cliente muda para SEDEX:");
        pedido.setCalculadoraFrete(new Sedex());
        System.out.printf("   Frete: R$ %.2f%n", pedido.calcularFrete());

        System.out.println("3. Sistema aplica promoção especial:");
        pedido.setCalculadoraFrete(p -> BigDecimal.ZERO);
        System.out.printf("   Frete: R$ %.2f (Grátis!)%n", pedido.calcularFrete());

        // Testando validação de CEP
        System.out.println();
        System.out.println("Testando validação de CEP:");
        try {
            PedidoFrete pedidoInvalido = new PedidoFrete("PED002", "123",
                    new BigDecimal("100"),
                    new BigDecimal("1"));
            pedidoInvalido.setCalculadoraFrete(new Pac());
            pedidoInvalido.calcularFrete();
        } catch (FreteInvalidoException e) {
            System.out.println("✅ CEP inválido capturado: " + e.getMessage());
        }

        System.out.println("✅ Strategy Pattern demonstrado com sucesso!");

        System.out.println();
    }
}