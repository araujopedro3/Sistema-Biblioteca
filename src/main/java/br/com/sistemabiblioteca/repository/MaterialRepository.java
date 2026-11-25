package br.com.sistemabiblioteca.repository;

import br.com.sistemabiblioteca.domain.MaterialAcervo;
import br.com.sistemabiblioteca.interfaces.Crud;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class MaterialRepository implements Crud<MaterialAcervo> {

    private final List<MaterialAcervo> materiais = new ArrayList<>();

    @Override
    public void salvar(MaterialAcervo material) {
        materiais.add(material);
    }

    @Override
    public List<MaterialAcervo> listar() {
        return List.copyOf(materiais);
    }

    @Override
    public MaterialAcervo buscar(String codigo) {
        for (MaterialAcervo material : materiais) {
            if (material.getCodigo().equalsIgnoreCase(codigo.trim())) {
                return material;
            }
        }
        return null;
    }

    public List<MaterialAcervo> buscarPorTitulo(String titulo) {
        String busca = titulo.trim().toLowerCase(Locale.ROOT);
        List<MaterialAcervo> encontrados = new ArrayList<>();

        for (MaterialAcervo material : materiais) {
            if (material.getTitulo().toLowerCase(Locale.ROOT).contains(busca)) {
                encontrados.add(material);
            }
        }
        return encontrados;
    }

    @Override
    public void atualizar(String codigo, MaterialAcervo material) {
        materiais.set(materiais.indexOf(buscarObrigatorio(codigo)), material);
    }

    @Override
    public void excluir(String codigo) {
        buscarObrigatorio(codigo).desativar();
    }

    public MaterialAcervo buscarObrigatorio(String codigo) {
        MaterialAcervo material = buscar(codigo);

        if (material == null) {
            throw new IllegalArgumentException("Material não encontrado.");
        }
        return material;
    }
}
