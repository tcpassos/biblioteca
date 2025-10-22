package br.unisinos.biblioteca;

class Aluno extends Usuario {
    private String curso;

    public Aluno(String nome, String id, String curso) {
        super(nome, id);
        this.curso = curso;
    }

    @Override
    public String exibirTipoUsuario() {
        return "Aluno";
    }
    
    public String getCurso() { return this.curso; }
}