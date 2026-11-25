package br.com.sistemabiblioteca.components;

import br.com.sistemabiblioteca.domain.Biblioteca;

public class MenuGeral {

    private final LeitorEntrada leitor = new LeitorEntrada();
    private final MenuPessoas menuPessoas;
    private final MenuAcervo menuAcervo;
    private final MenuEmprestimos menuEmprestimos;

    public MenuGeral(Biblioteca biblioteca) {
        this.menuPessoas = new MenuPessoas(biblioteca, leitor);
        this.menuAcervo = new MenuAcervo(biblioteca, leitor);
        this.menuEmprestimos = new MenuEmprestimos(biblioteca, leitor);
    }

    public void iniciar() {
        boolean executando = true;

        while (executando) {
            System.out.println("""

                    ===== MENU INICIAL =====
                    1 - Pessoas
                    2 - Acervo
                    3 - Empréstimos
                    0 - Sair
                    """);

            switch (leitor.lerTexto("Escolha uma opção: ")) {
                case "1" -> menuPessoas.exibir();
                case "2" -> menuAcervo.exibir();
                case "3" -> menuEmprestimos.exibir();
                case "0" -> executando = false;
                default -> System.out.println("Opção inválida.");
            }
        }

        System.out.println("Sistema encerrado.");
    }
}
