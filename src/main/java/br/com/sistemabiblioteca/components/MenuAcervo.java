package br.com.sistemabiblioteca.components;

import br.com.sistemabiblioteca.domain.Biblioteca;
import br.com.sistemabiblioteca.domain.Livro;
import br.com.sistemabiblioteca.domain.MaterialAcervo;
import br.com.sistemabiblioteca.domain.MidiaDigital;
import br.com.sistemabiblioteca.domain.Revista;

import java.util.List;

public class MenuAcervo {

    private final Biblioteca biblioteca;
    private final LeitorEntrada leitor;

    public MenuAcervo(Biblioteca biblioteca, LeitorEntrada leitor) {
        this.biblioteca = biblioteca;
        this.leitor = leitor;
    }

    public void exibir() {
        boolean voltar = false;

        while (!voltar) {
            System.out.println("""

                    ===== ACERVO =====
                    1 - Cadastrar material
                    2 - Listar materiais
                    3 - Buscar material por código
                    4 - Buscar material por título
                    5 - Atualizar material
                    6 - Desativar material
                    0 - Voltar ao menu inicial
                    """);

            try {
                switch (leitor.lerTexto("Escolha uma opção: ")) {
                    case "1" -> cadastrar();
                    case "2" -> mostrarLista(
                            biblioteca.listarMateriais(),
                            "Não há materiais cadastrados.");
                    case "3" -> mostrar(biblioteca.buscarMaterialPorCodigo(
                            leitor.lerTexto("Código do material: ")));
                    case "4" -> mostrarLista(
                            biblioteca.buscarMateriaisPorTitulo(
                                    leitor.lerTexto("Título ou parte dele: ")),
                            "Nenhum material encontrado.");
                    case "5" -> atualizar();
                    case "6" -> desativar();
                    case "0" -> voltar = true;
                    default -> System.out.println("Opção inválida.");
                }
            } catch (IllegalArgumentException | IllegalStateException erro) {
                System.out.println("Não foi possível concluir: " + erro.getMessage());
            }
        }
    }

    private void cadastrar() {
        System.out.println("Tipo: 1-Livro, 2-Revista, 3-Mídia digital");

        MaterialAcervo material = switch (leitor.lerTexto("Escolha: ")) {
            case "1" -> lerLivro();
            case "2" -> lerRevista();
            case "3" -> lerMidiaDigital();
            default -> throw new IllegalArgumentException(
                    "Tipo de material inválido."
            );
        };

        biblioteca.cadastrarMaterial(material);
        System.out.println("Material cadastrado.");
    }

    private Livro lerLivro() {
        String titulo = leitor.lerTexto("Título: ");
        String autor = leitor.lerTexto("Autor: ");
        String isbn = leitor.lerTexto("ISBN: ");
        return new Livro(titulo, autor, isbn);
    }

    private Revista lerRevista() {
        String titulo = leitor.lerTexto("Título: ");
        String codigo = leitor.lerTexto("Código da revista: ");
        String editora = leitor.lerTexto("Editora: ");
        String edicao = leitor.lerTexto("Edição: ");
        return new Revista(titulo, codigo, editora, edicao);
    }

    private MidiaDigital lerMidiaDigital() {
        String titulo = leitor.lerTexto("Título: ");
        String codigo = leitor.lerTexto("Código da mídia: ");
        String formato = leitor.lerTexto("Formato: ");
        String endereco = leitor.lerTexto("Endereço ou link: ");
        return new MidiaDigital(titulo, codigo, formato, endereco);
    }

    private void mostrar(MaterialAcervo material) {
        if (material == null) {
            System.out.println("Material não encontrado.");
        } else {
            System.out.println(material);
        }
    }

    private void mostrarLista(List<MaterialAcervo> materiais, String mensagemVazia) {
        if (materiais.isEmpty()) {
            System.out.println(mensagemVazia);
            return;
        }

        for (MaterialAcervo material : materiais) {
            System.out.println(material);
        }
    }

    private void atualizar() {
        MaterialAcervo material = biblioteca.buscarMaterialPorCodigo(
                leitor.lerTexto("Código do material: "));
        mostrar(material);

        if (material == null) {
            return;
        }

        String titulo = leitor.lerTexto("Novo título: ");

        if (material instanceof Livro livro) {
            String autor = leitor.lerTexto("Novo autor: ");
            biblioteca.atualizarLivro(livro, titulo, autor);
        } else if (material instanceof Revista revista) {
            String editora = leitor.lerTexto("Nova editora: ");
            String edicao = leitor.lerTexto("Nova edição: ");
            biblioteca.atualizarRevista(revista, titulo, editora, edicao);
        } else if (material instanceof MidiaDigital midia) {
            String formato = leitor.lerTexto("Novo formato: ");
            String endereco = leitor.lerTexto("Novo endereço ou link: ");
            biblioteca.atualizarMidiaDigital(midia, titulo, formato, endereco);
        }

        System.out.println("Material atualizado.");
    }

    private void desativar() {
        biblioteca.desativarMaterial(leitor.lerTexto("Código do material: "));
        System.out.println("Material desativado.");
    }
}
