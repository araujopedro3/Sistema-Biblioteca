package br.com.sistemabiblioteca.repository;

import br.com.sistemabiblioteca.domain.Emprestimo;
import br.com.sistemabiblioteca.interfaces.Crud;

import java.util.ArrayList;
import java.util.List;

public class EmprestimoRepository implements Crud<Emprestimo> {

    private final List<Emprestimo> emprestimos = new ArrayList<>();

    @Override
    public void salvar(Emprestimo emprestimo) {
        emprestimos.add(emprestimo);
    }

    @Override
    public List<Emprestimo> listar() {
        return List.copyOf(emprestimos);
    }

    @Override
    public Emprestimo buscar(String id) {
        for (Emprestimo emprestimo : emprestimos) {
            if (emprestimo.getId().equalsIgnoreCase(id.trim())) {
                return emprestimo;
            }
        }
        return null;
    }

    public boolean usuarioTemEmprestimoAtivo(String idUsuario) {
        for (Emprestimo emprestimo : emprestimos) {
            if (emprestimo.isAtivo()
                    && emprestimo.getUsuario().getId().equalsIgnoreCase(idUsuario)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void atualizar(String id, Emprestimo emprestimo) {
        emprestimos.set(emprestimos.indexOf(buscarObrigatorio(id)), emprestimo);
    }

    @Override
    public void excluir(String id) {
        buscarObrigatorio(id).cancelar();
    }

    public Emprestimo buscarObrigatorio(String id) {
        Emprestimo emprestimo = buscar(id);

        if (emprestimo == null) {
            throw new IllegalArgumentException("Empréstimo não encontrado.");
        }
        return emprestimo;
    }
}
