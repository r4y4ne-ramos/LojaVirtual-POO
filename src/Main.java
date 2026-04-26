import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Produto> produtos = new ArrayList<>();
        ArrayList<Cliente> clientes = new ArrayList<>();
        ArrayList<Venda> vendas = new ArrayList<>();
        ArrayList<Categoria> categorias = new ArrayList<>();

        categorias.add(new Categoria(1, "Ação", "Jogos de ação"));
        categorias.add(new Categoria(2, "Sandbox", "Mundo aberto"));

        produtos.add(new Produto(1, "FIFA", "Futebol", 200, categorias.get(0), null));
        produtos.add(new Produto(2, "Minecraft", "Construção", 100, categorias.get(1), null));

        int opcao = -1;

        do {
            try {
                System.out.println("\n===== MENU =====");
                System.out.println("1 - Cadastrar Cliente");
                System.out.println("2 - Listar Produtos");
                System.out.println("3 - Comprar");
                System.out.println("4 - Listar Clientes");
                System.out.println("5 - Cadastrar Produto");
                System.out.println("6 - Editar Produto");
                System.out.println("7 - Remover Produto");
                System.out.println("8 - Listar Vendas");
                System.out.println("0 - Sair");
                System.out.print("Escolha: ");

                opcao = sc.nextInt();
                sc.nextLine();

                switch(opcao) {

                    case 1:
                        System.out.print("ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Nome: ");
                        String nome = sc.nextLine();

                        System.out.print("Email: ");
                        String email = sc.nextLine();

                        clientes.add(new Cliente(id, nome, email));
                        System.out.println("Cliente cadastrado!");
                        break;

                    case 2:
                        for (Produto p : produtos) {
                            System.out.println(p.getId() + " - " + p.getNome() + " R$" + p.getPreco());
                        }
                        break;

                    case 3:
                        if (clientes.isEmpty()) {
                            System.out.println("Cadastre um cliente primeiro!");
                            break;
                        }

                        System.out.print("ID do cliente: ");
                        int idCliente = sc.nextInt();

                        Cliente clienteSelecionado = null;

                        for (Cliente c : clientes) {
                            if (c.getId() == idCliente) {
                                clienteSelecionado = c;
                                break;
                            }
                        }

                        if (clienteSelecionado == null) {
                            System.out.println("Cliente não encontrado!");
                            break;
                        }

                        Venda venda = new Venda(vendas.size() + 1, clienteSelecionado);

                        String continuar = "s";

                        do {
                            System.out.print("ID do produto: ");
                            int idProd = sc.nextInt();

                            Produto produtoSelecionado = null;

                            for (Produto p : produtos) {
                                if (p.getId() == idProd) {
                                    produtoSelecionado = p;
                                    break;
                                }
                            }

                            if (produtoSelecionado == null) {
                                System.out.println("Produto não encontrado!");
                                continue;
                            }

                            System.out.print("Quantidade: ");
                            int qtd = sc.nextInt();

                            venda.adicionarProduto(produtoSelecionado, qtd);

                            System.out.print("Adicionar mais? (s/n): ");
                            sc.nextLine();
                            continuar = sc.nextLine();

                        } while (continuar.equalsIgnoreCase("s"));

                        vendas.add(venda);

                        System.out.println("Venda realizada!");
                        System.out.println("Total: R$" + venda.calcularTotal());
                        break;

                    case 4:
                        for (Cliente c : clientes) {
                            System.out.println(c.getId() + " - " + c.getNome());
                        }
                        break;

                    case 5:
                        System.out.print("ID: ");
                        int idNovo = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Nome: ");
                        String nomeProd = sc.nextLine();

                        System.out.print("Descrição: ");
                        String desc = sc.nextLine();

                        System.out.print("Preço: ");
                        double preco = sc.nextDouble();

                        System.out.println("Escolha categoria:");
                        for (Categoria cat : categorias) {
                            System.out.println(cat.getId() + " - " + cat.getNome());
                        }

                        int idCat = sc.nextInt();

                        Categoria categoriaSelecionada = null;
                        for (Categoria cat : categorias) {
                            if (cat.getId() == idCat) {
                                categoriaSelecionada = cat;
                                break;
                            }
                        }

                        produtos.add(new Produto(idNovo, nomeProd, desc, preco, categoriaSelecionada, null));
                        System.out.println("Produto cadastrado!");
                        break;

                    case 6:
                        System.out.print("ID do produto: ");
                        int idEdit = sc.nextInt();
                        sc.nextLine();

                        for (Produto p : produtos) {
                            if (p.getId() == idEdit) {

                                System.out.print("Novo nome: ");
                                p.setNome(sc.nextLine());

                                System.out.print("Novo preço: ");
                                p.setPreco(sc.nextDouble());

                                System.out.println("Atualizado!");
                                break;
                            }
                        }
                        break;

                    case 7:
                        System.out.print("ID do produto: ");
                        int idRemover = sc.nextInt();

                        produtos.removeIf(p -> p.getId() == idRemover);
                        System.out.println("Removido!");
                        break;

                    case 8:
                        for (Venda v : vendas) {
                            System.out.println("Venda ID: " + v.getId());
                            System.out.println("Cliente: " + v.getCliente().getNome());
                            System.out.println("Total: R$" + v.calcularTotal());
                            System.out.println("-------------------");
                        }
                        break;

                    case 0:
                        System.out.println("Saindo...");
                        break;

                    default:
                        System.out.println("Opção inválida!");
                }

            } catch (Exception e) {
                System.out.println("Erro! Digite corretamente.");
                sc.nextLine();
            }

        } while(opcao != 0);

        sc.close();
    }
}