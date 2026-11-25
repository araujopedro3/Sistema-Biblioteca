package br.com.sistemabiblioteca.domain;

public abstract class MaterialAcervo {

    private final String codigo;
    private String titulo;
    private boolean disponivel;
    private boolean ativo;

    protected MaterialAcervo(String codigo, String titulo) {
        this.codigo = validarTexto(codigo, "O código é obrigatório.");
        this.titulo = validarTexto(titulo, "O título é obrigatório.");
        this.disponivel = true;
        this.ativo = true;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public boolean isDisponivel() {
        return ativo && disponivel;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public abstract String getTipo();

    public abstract String getDetalhes();

    public void desativar() {
        validarAtivo();

        if (!disponivel) {
            throw new IllegalStateException(
                    "Não é possível desativar material emprestado."
            );
        }

        this.ativo = false;
    }

    // Visíveis apenas no pacote: somente Emprestimo altera a disponibilidade.
    void emprestar() {
        validarAtivo();

        if (!disponivel) {
            throw new IllegalStateException("Material indisponível.");
        }

        this.disponivel = false;
    }

    void devolver() {
        this.disponivel = true;
    }

    protected void alterarTitulo(String titulo) {
        this.titulo = titulo;
    }

    protected void validarAtivo() {
        if (!ativo) {
            throw new IllegalStateException("Este material está inativo.");
        }
    }

    protected static String validarTexto(String valor, String mensagem) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException(mensagem);
        }
        return valor.trim();
    }

    private String getSituacao() {
        if (!ativo) {
            return "Inativo";
        }
        return disponivel ? "Disponível" : "Emprestado";
    }

    @Override
    public String toString() {
        return getTipo() + " | Código: " + codigo
                + " | Título: " + titulo
                + " | " + getDetalhes()
                + " | " + getSituacao();
    }
}
