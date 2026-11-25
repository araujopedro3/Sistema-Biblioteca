package br.com.sistemabiblioteca.repository;

import br.com.sistemabiblioteca.domain.Usuario;
import br.com.sistemabiblioteca.interfaces.Crud;

import java.util.ArrayList;
import java.util.List;

public class UsuarioRepository implements Crud<Usuario> {

    private final List<Usuario> usuarios = new ArrayList<>();

    @Override
    public void salvar(Usuario usuario) {
        usuarios.add(usuario);
    }

    @Override
    public List<Usuario> listar() {
        return List.copyOf(usuarios);
    }

    @Override
    public Usuario buscar(String id) {
        for (Usuario usuario : usuarios) {
            if (usuario.getId().equalsIgnoreCase(id.trim())) {
                return usuario;
            }
        }
        return null;
    }

    public Usuario buscarPorCpf(String cpf) {
        String cpfProcurado = somenteNumeros(cpf);

        for (Usuario usuario : usuarios) {
            if (somenteNumeros(usuario.getCpf()).equals(cpfProcurado)) {
                return usuario;
            }
        }
        return null;
    }

    @Override
    public void atualizar(String id, Usuario usuario) {
        usuarios.set(usuarios.indexOf(buscarObrigatorio(id)), usuario);
    }

    @Override
    public void excluir(String id) {
        buscarObrigatorio(id).desativar();
    }

    public Usuario buscarObrigatorio(String id) {
        Usuario usuario = buscar(id);

        if (usuario == null) {
            throw new IllegalArgumentException("Usuário não encontrado.");
        }
        return usuario;
    }

    private String somenteNumeros(String cpf) {
        return cpf.replaceAll("[^0-9]", "");
    }
}
