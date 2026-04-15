package service;

import java.util.ArrayList;

import model.Emprestimo;
import model.Livro;
import model.Usuario;

public class Biblioteca {
    private ArrayList<Livro> livros;
    private ArrayList<Usuario> usuarios;
    private ArrayList<Emprestimo> emprestimos;

    public Biblioteca() {
        livros = new ArrayList<>();
        usuarios = new ArrayList<>();
        emprestimos = new ArrayList<>();
    }

    public void adicionarLivro(Livro livro) {
        livros.add(livro);
    }

    public void adicionarUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }

    public void listarLivros() {
        System.out.println("===== LISTA DE LIVROS =====");
        for (Livro livro : livros) {
            System.out.println(livro);
        }
    }

    public Livro buscarLivroPorTitulo(String titulo) {
        for (Livro livro : livros) {
            if (livro.getTitulo().equalsIgnoreCase(titulo)) {
                return livro;
            }
        }
        return null;
    }

    public Usuario autenticar(String login, String senha) {
        for (Usuario usuario : usuarios) {
            if (usuario.getLogin().equals(login) && usuario.getSenha().equals(senha)) {
                return usuario;
            }
        }
        return null;
    }

    public boolean realizarEmprestimo(Usuario usuario, Livro livro) {
        if (livro.getQuantidadeDisponivel() > 0) {
            livro.emprestar();
            emprestimos.add(new Emprestimo(usuario, livro));
            return true;
        }
        return false;
    }

    public boolean devolverLivro(Usuario usuario, String titulo) {
        for (int i = 0; i < emprestimos.size(); i++) {
            Emprestimo emprestimo = emprestimos.get(i);

            if (emprestimo.getUsuario().getLogin().equals(usuario.getLogin()) &&
                emprestimo.getLivro().getTitulo().equalsIgnoreCase(titulo)) {

                long diasAtraso = emprestimo.calcularDiasAtraso();
                double multa = emprestimo.calcularMulta();

                emprestimo.getLivro().devolver();
                emprestimos.remove(i);

                if (diasAtraso > 0) {
                    System.out.println("Livro devolvido com atraso de " + diasAtraso + " dias.");
                    System.out.println("Multa a pagar: R$ " + multa);
                }

                return true;
            }
        }

        return false;
    }

    public void listarEmprestimosDoUsuario(Usuario usuario) {
        System.out.println("===== MEUS EMPRÉSTIMOS =====");
        boolean encontrou = false;

        for (Emprestimo emprestimo : emprestimos) {
            if (emprestimo.getUsuario().getLogin().equals(usuario.getLogin())) {
                System.out.println(emprestimo);
                encontrou = true;
            }
        }

        if (!encontrou) {
            System.out.println("Nenhum empréstimo encontrado.");
        }
    }
}