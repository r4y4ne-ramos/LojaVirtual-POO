public class Produto {
    private int id;
    private String nome;
    private String descricao;
    private double preco;
    private Categoria categoria;
    private Fornecedor fornecedor;

    public Produto(int id, String nome, String descricao, double preco,
                   Categoria categoria, Fornecedor fornecedor) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
        this.categoria = categoria;
        this.fornecedor = fornecedor;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public double getPreco() { return preco; }

    public void setNome(String nome) { this.nome = nome; }
    public void setPreco(double preco) { this.preco = preco; }
}