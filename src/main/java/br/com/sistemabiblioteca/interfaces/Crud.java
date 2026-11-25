package br.com.sistemabiblioteca.interfaces;

import java.util.List;

public interface Crud<T> {

    void salvar(T objeto);

    List<T> listar();

    // Retorna null quando a chave não existe.
    T buscar(String chave);

    void atualizar(String chave, T objeto);

    // Exclusão lógica: o registro permanece no histórico.
    void excluir(String chave);
}
