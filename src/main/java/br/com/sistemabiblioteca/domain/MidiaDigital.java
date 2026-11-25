package br.com.sistemabiblioteca.domain;

public class MidiaDigital extends MaterialAcervo {

    private String formato;
    private String endereco;

    public MidiaDigital(
            String titulo,
            String codigo,
            String formato,
            String endereco
    ) {
        super(codigo, titulo);
        this.formato = validarTexto(formato, "O formato é obrigatório.");
        this.endereco = validarTexto(endereco, "O endereço é obrigatório.");
    }

    public String getFormato() {
        return formato;
    }

    public String getEndereco() {
        return endereco;
    }

    public void atualizar(String titulo, String formato, String endereco) {
        validarAtivo();

        String novoTitulo = validarTexto(titulo, "O título é obrigatório.");
        String novoFormato = validarTexto(formato, "O formato é obrigatório.");
        String novoEndereco = validarTexto(endereco, "O endereço é obrigatório.");

        alterarTitulo(novoTitulo);
        this.formato = novoFormato;
        this.endereco = novoEndereco;
    }

    @Override
    public String getTipo() {
        return "Mídia digital";
    }

    @Override
    public String getDetalhes() {
        return "Formato: " + formato + " | Endereço: " + endereco;
    }
}
