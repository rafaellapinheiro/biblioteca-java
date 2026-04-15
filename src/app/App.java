package app;

import java.util.Scanner;

import model.Livro;
import model.Usuario;
import service.Biblioteca;

public class App {
    static Scanner scanner = new Scanner(System.in);
    static Biblioteca biblioteca = new Biblioteca();
    static Usuario usuarioLogado = null;

    public static void main(String[] args) {
        cadastrarDadosIniciais();
        exibirMenuPrincipal();
    }

    public static void cadastrarDadosIniciais() {
        biblioteca.adicionarUsuario(new Usuario("admin", "321", "Administrador"));
        biblioteca.adicionarUsuario(new Usuario("Rafaella", "321", "Leitora"));

        biblioteca.adicionarLivro(new Livro("Dom Casmurro", "Machado de Assis", "Literatura Brasileira", 20));
        biblioteca.adicionarLivro(new Livro("O Pequeno Príncipe", "Antoine de Saint-Exupéry", "Fábula", 34));
        biblioteca.adicionarLivro(new Livro("Iracema", "José de Alencar", "Literatura Brasileira", 15));
    }

    public static void exibirMenuPrincipal() {
        int opcao;

        do {
            System.out.println("===== SISTEMA DE BIBLIOTECA =====");
            System.out.println("1. Login");
            System.out.println("2. Listar livros");
            System.out.println("3. Buscar livro por título");
            System.out.println("4. Sair");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    fazerLogin();
                    break;
                case 2:
                    biblioteca.listarLivros();
                    break;
                case 3:
                    buscarLivroPorTitulo();
                    break;
                case 4:
                    System.out.println("Encerrando o sistema.");
                    break;
                default:
                    System.out.println("Opção inválida.");
                    break;
            }
        } while (opcao != 4);
    }

    public static void fazerLogin() {
        System.out.print("Usuário: ");
        String login = scanner.nextLine();

        System.out.print("Senha: ");
        String senha = scanner.nextLine();

        usuarioLogado = biblioteca.autenticar(login, senha);

        if (usuarioLogado != null) {
            System.out.println("Login realizado com sucesso. Bem-vinda, " + usuarioLogado.getNome() + "!");
            menuUsuario();
        } else {
            System.out.println("Usuário ou senha inválidos.");
        }
    }

    public static void menuUsuario() {
        int opcao;

        do {
            System.out.println("===== MENU DO USUÁRIO =====");
            System.out.println("1. Listar livros");
            System.out.println("2. Buscar livro por título");
            System.out.println("3. Realizar empréstimo");
            System.out.println("4. Devolver livro");
            System.out.println("5. Ver meus empréstimos");
            System.out.println("6. Logout");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    biblioteca.listarLivros();
                    break;
                case 2:
                    buscarLivroPorTitulo();
                    break;
                case 3:
                    realizarEmprestimo();
                    break;
                case 4:
                    devolverLivro();
                    break;
                case 5:
                    biblioteca.listarEmprestimosDoUsuario(usuarioLogado);
                    break;
                case 6:
                    System.out.println("Logout realizado.");
                    usuarioLogado = null;
                    break;
                default:
                    System.out.println("Opção inválida.");
                    break;
            }
        } while (opcao != 6);
    }

    public static void buscarLivroPorTitulo() {
        System.out.print("Digite o título do livro: ");
        String titulo = scanner.nextLine();

        Livro livro = biblioteca.buscarLivroPorTitulo(titulo);

        if (livro != null) {
            System.out.println("Livro encontrado: " + livro);
        } else {
            System.out.println("Livro não encontrado.");
        }
    }

    public static void realizarEmprestimo() {
        System.out.print("Digite o título do livro para empréstimo: ");
        String titulo = scanner.nextLine();

        Livro livro = biblioteca.buscarLivroPorTitulo(titulo);

        if (livro == null) {
            System.out.println("Livro não encontrado.");
            return;
        }

        boolean sucesso = biblioteca.realizarEmprestimo(usuarioLogado, livro);

        if (sucesso) {
            System.out.println("Empréstimo realizado com sucesso.");
        } else {
            System.out.println("Não foi possível realizar o empréstimo. Livro indisponível.");
        }
    }

    public static void devolverLivro() {
        System.out.print("Digite o título do livro para devolução: ");
        String titulo = scanner.nextLine();

        boolean devolvido = biblioteca.devolverLivro(usuarioLogado, titulo);

        if (devolvido) {
            System.out.println("Livro devolvido com sucesso.");
        } else {
            System.out.println("Você não possui esse livro emprestado.");
        }
    }
}