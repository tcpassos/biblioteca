package br.unisinos.biblioteca;

abstract class Usuario {
    protected String nome;
    protected String id;

    public Usuario(String nome, String id) {
        this.nome = nome;
        this.id = id;
    }

    public abstract String exibirTipoUsuario();

    public String getNome() { return this.nome; }
    public String getId() { return this.id; }
}