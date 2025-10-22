package br.unisinos.biblioteca;

class Livro {
    private String titulo;
    private String autor;
    private String isbn;
    private boolean disponivel;

    // Construtor
    public Livro(String titulo, String autor, String isbn) {
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.disponivel = true;
    }

    public boolean emprestar() {
        if (this.disponivel) {
            this.disponivel = false;
            System.out.println("Livro emprestado com sucesso! Título: '" + this.titulo + "'");
            return true;
        } else {
            System.out.println("ERRO: O livro '" + this.titulo + "' não está disponível.");
            return false;
        }
    }

    public void devolver() {
        this.disponivel = true;
        System.out.println("Devolução realizada com sucesso! Título: '" + this.titulo + "'");
    }

    public void exibirInformacoes() {
        System.out.println("--- Info Livro ---");
        System.out.println("  Título: " + this.titulo);
        System.out.println("  Autor: " + this.autor);
        System.out.println("  ISBN: " + this.isbn);
        System.out.println("  Disponível: " + (this.disponivel ? "Sim" : "Não"));
    }
    
    public String getTitulo() { return this.titulo; }
}