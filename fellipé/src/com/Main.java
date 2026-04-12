import java.util.*;

public class Main {
    static ArrayList<Produto> lista = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    static int id = 1;

    public static void main(String[] args) {
        int op;

        do {
            System.out.println("\n1-Cadastrar  2-Listar  3-Buscar  4-Remover  0-Sair");
            op = sc.nextInt();
            sc.nextLine();

            if (op == 1) cadastrar();
            else if (op == 2) listar();
            else if (op == 3) buscar();
            else if (op == 4) remover();
            else if (op == 0) System.out.println("Saindo...");
            else System.out.println("Opção inválida");

        } while (op != 0);
    }

    static void cadastrar() {
        System.out.print("Nome: ");
        String nome = sc.nextLine();

        if (!Validacao.nomeValido(nome)) {
            System.out.println("Nome inválido");
            return;
        }

        System.out.print("Preço: ");
        double preco = sc.nextDouble();
        sc.nextLine();

        if (!Validacao.precoValido(preco)) {
            System.out.println("Preço inválido");
            return;
        }

        System.out.print("Validade: ");
        String val = sc.nextLine();

        if (!Validacao.dataValida(val)) {
            System.out.println("Data inválida");
            return;
        }

        Produto p = new Produto(id++, nome, preco, val);
        lista.add(p);

        System.out.println("Cadastrado!");
    }

    static void listar() {
        if (lista.isEmpty()) {
            System.out.println("Lista vazia");
            return;
        }

        for (Produto p : lista) {
            System.out.println(p);
        }
    }

    static void buscar() {
        System.out.print("ID: ");
        int busca = sc.nextInt();

        for (Produto p : lista) {
            if (p.id == busca) {
                System.out.println(p);
                return;
            }
        }

        System.out.println("Não encontrado");
    }

    static void remover() {
        System.out.print("ID: ");
        int busca = sc.nextInt();

        for (Produto p : lista) {
            if (p.id == busca) {
                lista.remove(p);
                System.out.println("Removido");
                return;
            }
        }

        System.out.println("Não encontrado");
    }
}