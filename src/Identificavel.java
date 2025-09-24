import java.util.*;

interface Identificavel<ID> {
    ID getId();
}

class EntidadeNaoEncontradaException extends RuntimeException {
    public EntidadeNaoEncontradaException(String mensagem) {
        super(mensagem);
    }
}

interface IRepository<T extends Identificavel<ID>, ID> {
    T salvar(T entidade);
    Optional<T> buscarPorId(ID id);
    List<T> listarTodos();
    void remover(ID id) throws EntidadeNaoEncontradaException;
    boolean existe(ID id);
}

class InMemoryRepository<T extends Identificavel<ID>, ID> implements IRepository<T, ID> {
    private final Map<ID, T> storage = new HashMap<>();

    @Override
    public T salvar(T entidade) {
        if (entidade == null || entidade.getId() == null) {
            throw new IllegalArgumentException("Entidade e ID não podem ser nulos");
        }
        storage.put(entidade.getId(), entidade);
        return entidade;
    }

    @Override
    public Optional<T> buscarPorId(ID id) {
        if (id == null) {
            throw new IllegalArgumentException("ID não pode ser nulo");
        }
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<T> listarTodos() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public void remover(ID id) throws EntidadeNaoEncontradaException {
        if (id == null) {
            throw new IllegalArgumentException("ID não pode ser nulo");
        }
        if (!storage.containsKey(id)) {
            throw new EntidadeNaoEncontradaException("Entidade não encontrada: " + id);
        }
        storage.remove(id);
    }

    @Override
    public boolean existe(ID id) {
        return id != null && storage.containsKey(id);
    }
}

class ProdutoRepo implements Identificavel<String> {
    private final String id;
    private final String nome;
    private final double preco;

    public ProdutoRepo(String id, String nome, double preco) {
        this.id = id;
        this.nome = nome;
        this.preco = preco;
    }

    @Override
    public String getId() { return id; }
    public String getNome() { return nome; }
    public double getPreco() { return preco; }
}

class FuncionarioRepo implements Identificavel<Long> {
    private final Long id;
    private final String nome;
    private final String email;

    public FuncionarioRepo(Long id, String nome, String email) {
        this.id = id;
        this.nome = nome;
        this.email = email;
    }

    @Override
    public Long getId() { return id; }
    public String getNome() { return nome; }
    public String getEmail() { return email; }
}
