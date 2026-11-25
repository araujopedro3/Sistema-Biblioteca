package br.com.sistemabiblioteca.domain;

public class Livro extends MaterialAcervo {

    private String autor;

    public Livro(String titulo, String autor, String isbn) {
        super(isbn, titulo);
        this.autor = validarTexto(autor, "O autor é obrigatório.");
    }

    public String getIsbn() {
        return getCodigo();
    }

    public String getAutor() {
        return autor;
    }

    public void atualizar(String titulo, String autor) {
        validarAtivo();

        // Valida tudo antes de alterar, para não deixar dados pela metade.
        String novoTitulo = validarTexto(titulo, "O título é obrigatório.");
        String novoAutor = validarTexto(autor, "O autor é obrigatório.");

        alterarTitulo(novoTitulo);
        this.autor = novoAutor;
    }

    @Override
    public String getTipo() {
        return "Livro";
    }

    @Override
    public String getDetalhes() {
        return "Autor: " + autor;
    }
}
