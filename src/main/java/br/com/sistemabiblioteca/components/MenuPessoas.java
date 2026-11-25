package br.com.sistemabiblioteca.components;

import br.com.sistemabiblioteca.domain.Biblioteca;
import br.com.sistemabiblioteca.domain.TipoUsuario;
import br.com.sistemabiblioteca.domain.Usuario;

import java.util.List;

public class MenuPessoas {

    private final Biblioteca biblioteca;
    private final LeitorEntrada leitor;

    public MenuPessoas(Biblioteca biblioteca, LeitorEntrada leitor) {
        this.biblioteca = biblioteca;
        this.leitor = leitor;
    }

    public void exibir() {
        boolean voltar = false;

        while (!voltar) {
            System.out.println("""

                    ===== PESSOAS =====
                    1 - Cadastrar pessoa
                    2 - Listar pessoas
                    3 - Buscar pessoa por ID
                    4 - Buscar pessoa por CPF
                    5 - Atualizar pessoa
                    6 - Desativar pessoa
                    0 - Voltar ao menu inicial
                    """);

            try {
                switch (leitor.lerTexto("Escolha uma opção: ")) {
                    case "1" -> cadastrar();
                    case "2" -> listar();
                    case "3" -> mostrar(biblioteca.buscarUsuarioPorId(
                            leitor.lerTexto("ID da pessoa: ")));
                    case "4" -> mostrar(biblioteca.buscarUsuarioPorCpf(
                            leitor.lerTexto("CPF da pessoa: ")));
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
        String nome = leitor.lerTexto("Nome: ");
        int idade = leitor.lerInteiro("Idade: ");
        String cpf = leitor.lerTexto("CPF: ");
        String email = leitor.lerTexto("E-mail: ");
        TipoUsuario tipo = leitor.lerTipoUsuario();

        Usuario usuario = biblioteca.cadastrarUsuario(nome, idade, cpf, email, tipo);
        System.out.println("Pessoa cadastrada. ID: " + usuario.getId());
    }

    private void listar() {
        List<Usuario> usuarios = biblioteca.listarUsuarios();

        if (usuarios.isEmpty()) {
            System.out.println("Não há pessoas cadastradas.");
            return;
        }

        for (Usuario usuario : usuarios) {
            System.out.println(usuario);
        }
    }

    private void mostrar(Usuario usuario) {
        if (usuario == null) {
            System.out.println("Pessoa não encontrada.");
        } else {
            System.out.println(usuario);
        }
    }

    private void atualizar() {
        String id = leitor.lerTexto("ID da pessoa que deseja atualizar: ");
        Usuario usuario = biblioteca.buscarUsuarioPorId(id);
        mostrar(usuario);

        if (usuario == null) {
            return;
        }

        String nome = leitor.lerTexto("Novo nome: ");
        int idade = leitor.lerInteiro("Nova idade: ");
        String cpf = leitor.lerTexto("Novo CPF: ");
        String email = leitor.lerTexto("Novo e-mail: ");
        TipoUsuario tipo = leitor.lerTipoUsuario();

        biblioteca.atualizarUsuario(id, nome, idade, cpf, email, tipo);
        System.out.println("Pessoa atualizada.");
    }

    private void desativar() {
        biblioteca.desativarUsuario(leitor.lerTexto("ID da pessoa: "));
        System.out.println("Pessoa desativada.");
    }
}
