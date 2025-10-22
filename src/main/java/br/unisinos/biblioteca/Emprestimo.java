package br.unisinos.biblioteca;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

class Emprestimo {
    private Livro livro;
    private Usuario usuario;
    private LocalDate dataEmprestimo;
    private LocalDate dataDevolucao;

    public Emprestimo(Livro livro, Usuario usuario, LocalDate dataEmprestimo) {
        this.livro = livro;
        this.usuario = usuario;
        this.dataEmprestimo = dataEmprestimo;
        this.dataDevolucao = dataEmprestimo.plusDays(14);
    }

    public void exibirResumoEmprestimo() {
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        
        System.out.println("\nResumo do Empréstimo:");
        System.out.println("Livro: " + this.livro.getTitulo());
        System.out.println("Data de Devolução: " + this.dataDevolucao.format(dtf));
        String tipoUsr = this.usuario.exibirTipoUsuario();
        
        System.out.println("Usuário: " + this.usuario.getNome() + " (" + tipoUsr + ")");
        System.out.println("Data do Empréstimo: " + this.dataEmprestimo.format(dtf));
    }
}