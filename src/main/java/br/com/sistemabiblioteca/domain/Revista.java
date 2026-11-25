package br.com.sistemabiblioteca.domain;

public class Revista extends MaterialAcervo {

    private String editora;
    private String edicao;

    public Revista(String titulo, String codigo, String editora, String edicao) {
        super(codigo, titulo);
        this.editora = validarTexto(editora, "A editora é obrigatória.");
        this.edicao = validarTexto(edicao, "A edição é obrigatória.");
    }

    public String getEditora() {
        return editora;
    }

    public String getEdicao() {
        return edicao;
    }

    public void atualizar(String titulo, String editora, String edicao) {
        validarAtivo();

        String novoTitulo = validarTexto(titulo, "O título é obrigatório.");
        String novaEditora = validarTexto(editora, "A editora é obrigatória.");
        String novaEdicao = validarTexto(edicao, "A edição é obrigatória.");

        alterarTitulo(novoTitulo);
        this.editora = novaEditora;
        this.edicao = novaEdicao;
    }

    @Override
    public String getTipo() {
        return "Revista";
    }

    @Override
    public String getDetalhes() {
        return "Editora: " + editora + " | Edição: " + edicao;
    }
}
