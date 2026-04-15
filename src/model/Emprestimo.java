package model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Emprestimo {
    private Usuario usuario;
    private Livro livro;
    private LocalDate dataEmprestimo;
    private LocalDate dataDevolucaoPrevista;

    public Emprestimo(Usuario usuario, Livro livro) {
        this.usuario = usuario;
        this.livro = livro;
        this.dataEmprestimo = LocalDate.now();
        this.dataDevolucaoPrevista = dataEmprestimo.plusDays(7);
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public Livro getLivro() {
        return livro;
    }

    public long calcularDiasAtraso() {
        LocalDate hoje = LocalDate.now();

        if (hoje.isAfter(dataDevolucaoPrevista)) {
            return ChronoUnit.DAYS.between(dataDevolucaoPrevista, hoje);
        }

        return 0;
    }

    public double calcularMulta() {
        return calcularDiasAtraso() * 2.0;
    }

    @Override
    public String toString() {
        return "Usuário: " + usuario.getNome() +
               " | Livro: " + livro.getTitulo() +
               " | Empréstimo: " + dataEmprestimo +
               " | Devolução prevista: " + dataDevolucaoPrevista +
               " | Dias de atraso: " + calcularDiasAtraso() +
               " | Multa: R$ " + calcularMulta();
    }
}