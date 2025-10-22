package br.unisinos.biblioteca;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("Iniciando Sistema de Biblioteca da Ana Maria");
        System.out.println("==========================================");

        // Cadastro de Livros
        System.out.println("\n[Cenário 1: Cadastro de Livros]");
        Livro livro1 = new Livro("Introdução à POO", "Maria Adelina", "978-3-16-148410-0");
        Livro livro2 = new Livro("Prolog para Iniciantes", "Ana Maria", "978-0-26-110221-7");
        livro1.exibirInformacoes();
        livro2.exibirInformacoes();

        // Cadastro de um Aluno e um Professor
        System.out.println("\n[Cenário 2: Cadastro de Usuários]");
        Aluno aluno1 = new Aluno("João Silva", "A123", "Ciência da Computação");
        Professor prof1 = new Professor("Ana Maria", "P456", "Escola Politécnica");
        System.out.println("Usuário 1: " + aluno1.getNome() + " (ID: " + aluno1.getId() + ")");
        System.out.println("Usuário 2: " + prof1.getNome() + " (ID: " + prof1.getId() + ")");

        // Empréstimo de Livros
        System.out.println("\n[Cenário 3: Empréstimo de Livros]");
        List<Emprestimo> emprestimosAtivos = new ArrayList<>();
        
        if (livro1.emprestar()) {
            LocalDate hoje = LocalDate.now();
            Emprestimo emp1 = new Emprestimo(livro1, aluno1, hoje);
            emprestimosAtivos.add(emp1);
            
            emp1.exibirResumoEmprestimo();
        }

        System.out.println("\nTentando emprestar o mesmo livro para a Professora...");
        if (livro1.emprestar()) {
            LocalDate hoje = LocalDate.now();
            Emprestimo emp2 = new Emprestimo(livro1, prof1, hoje);
            emprestimosAtivos.add(emp2);
            emp2.exibirResumoEmprestimo();
        }

        // Devolução de livros
        System.out.println("\n[Cenário 5: Devolução de Livros]");
        livro1.exibirInformacoes();
        livro1.devolver();
        livro1.exibirInformacoes();

        // Exibição de dados dos usuários
        System.out.println("\n[Cenário 4: Exibição de Dados dos Usuários]");
        System.out.printf("Nome: %s, Tipo: %s, Curso: %s\n", 
            aluno1.getNome(), aluno1.exibirTipoUsuario(), aluno1.getCurso());
        System.out.printf("Nome: %s, Tipo: %s, Depto: %s\n", 
            prof1.getNome(), prof1.exibirTipoUsuario(), prof1.getDepartamento());
    }
}