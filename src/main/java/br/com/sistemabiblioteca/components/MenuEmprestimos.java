package br.com.sistemabiblioteca.components;

import br.com.sistemabiblioteca.domain.Biblioteca;
import br.com.sistemabiblioteca.domain.Emprestimo;

import java.util.List;

public class MenuEmprestimos {

    private final Biblioteca biblioteca;
    private final LeitorEntrada leitor;

    public MenuEmprestimos(Biblioteca biblioteca, LeitorEntrada leitor) {
        this.biblioteca = biblioteca;
        this.leitor = leitor;
    }

    public void exibir() {
        boolean voltar = false;

        while (!voltar) {
            System.out.println("""

                    ===== EMPRÉSTIMOS =====
                    1 - Realizar empréstimo
                    2 - Listar empréstimos
                    3 - Buscar empréstimo por ID
                    4 - Renovar empréstimo
                    5 - Registrar devolução
                    6 - Cancelar empréstimo
                    0 - Voltar ao menu inicial
                    """);

            try {
                switch (leitor.lerTexto("Escolha uma opção: ")) {
                    case "1" -> realizar();
                    case "2" -> listar();
                    case "3" -> buscar();
                    case "4" -> renovar();
                    case "5" -> devolver();
                    case "6" -> cancelar();
                    case "0" -> voltar = true;
                    default -> System.out.println("Opção inválida.");
                }
            } catch (IllegalArgumentException | IllegalStateException erro) {
                System.out.println("Não foi possível concluir: " + erro.getMessage());
            }
        }
    }

    private void realizar() {
        String idUsuario = leitor.lerTexto("ID da pessoa: ");
        String codigo = leitor.lerTexto("Código do material: ");

        Emprestimo emprestimo = biblioteca.realizarEmprestimo(idUsuario, codigo);

        System.out.println("Empréstimo registrado:");
        System.out.println(emprestimo);
    }

    private void listar() {
        List<Emprestimo> emprestimos = biblioteca.listarEmprestimos();

        if (emprestimos.isEmpty()) {
            System.out.println("Não há empréstimos registrados.");
            return;
        }

        for (Emprestimo emprestimo : emprestimos) {
            System.out.println(emprestimo);
        }
    }

    private void buscar() {
        Emprestimo emprestimo = biblioteca.buscarEmprestimoPorId(lerId());

        if (emprestimo == null) {
            System.out.println("Empréstimo não encontrado.");
        } else {
            System.out.println(emprestimo);
        }
    }

    private void renovar() {
        Emprestimo emprestimo = biblioteca.renovarEmprestimo(lerId());
        System.out.println("Empréstimo renovado:");
        System.out.println(emprestimo);
    }

    private void devolver() {
        Emprestimo emprestimo = biblioteca.devolverEmprestimo(lerId());
        System.out.println("Devolução registrada.");
        System.out.printf("Multa: R$ %.2f%n", emprestimo.getMulta());
    }

    private void cancelar() {
        biblioteca.cancelarEmprestimo(lerId());
        System.out.println("Empréstimo cancelado.");
    }

    private String lerId() {
        return leitor.lerTexto("ID do empréstimo: ");
    }
}
