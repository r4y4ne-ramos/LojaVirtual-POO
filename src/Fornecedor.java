public class Fornecedor {
    private int id;
    private String nome;
    private String contato;

    public Fornecedor(int id, String nome, String contato) {
        this.id = id;
        this.nome = nome;
        this.contato = contato;
    }

    public String getNome() {
        return nome;
    }
}