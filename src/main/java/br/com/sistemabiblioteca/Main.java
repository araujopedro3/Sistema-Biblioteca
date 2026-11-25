package br.com.sistemabiblioteca;

import br.com.sistemabiblioteca.components.MenuGeral;
import br.com.sistemabiblioteca.domain.Biblioteca;

public class Main {

    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();
        MenuGeral menu = new MenuGeral(biblioteca);

        menu.iniciar();
    }
}
