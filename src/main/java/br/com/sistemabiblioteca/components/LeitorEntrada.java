package br.com.sistemabiblioteca.components;

import br.com.sistemabiblioteca.domain.TipoUsuario;

import java.util.Locale;
import java.util.Scanner;

public class LeitorEntrada {

    private final Scanner scanner = new Scanner(System.in);

    public String lerTexto(String mensagem) {
        System.out.print(mensagem);
        return scanner.nextLine().trim();
    }

    public int lerInteiro(String mensagem) {
        try {
            return Integer.parseInt(lerTexto(mensagem));
        } catch (NumberFormatException erro) {
            throw new IllegalArgumentException(
                    "Digite um número inteiro válido."
            );
        }
    }

    public TipoUsuario lerTipoUsuario() {
        System.out.println("Tipos: ALUNO, PROFESSOR ou COMUNIDADE");
        String tipo = lerTexto("Tipo da pessoa: ");

        try {
            return TipoUsuario.valueOf(tipo.toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException erro) {
            throw new IllegalArgumentException(
                    "Tipo inválido. Use ALUNO, PROFESSOR ou COMUNIDADE."
            );
        }
    }
}
