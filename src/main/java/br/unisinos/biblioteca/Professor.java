package br.unisinos.biblioteca;

class Professor extends Usuario {
    private String departamento;

    public Professor(String nome, String id, String departamento) {
        super(nome, id);
        this.departamento = departamento;
    }

    @Override
    public String exibirTipoUsuario() {
        return "Professor";
    }
    
    public String getDepartamento() { return this.departamento; }
}