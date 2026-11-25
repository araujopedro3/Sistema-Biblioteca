package br.com.sistemabiblioteca.domain;

import br.com.sistemabiblioteca.repository.EmprestimoRepository;
import br.com.sistemabiblioteca.repository.MaterialRepository;
import br.com.sistemabiblioteca.repository.UsuarioRepository;

import java.util.List;

public class Biblioteca {

    private final UsuarioRepository usuarios = new UsuarioRepository();
    private final MaterialRepository materiais = new MaterialRepository();
    private final EmprestimoRepository emprestimos = new EmprestimoRepository();

    // ===== USUÁRIOS =====

    public Usuario cadastrarUsuario(
            String nome,
            int idade,
            String cpf,
            String email,
            TipoUsuario tipo
    ) {
        // Valida antes de criar, para não gastar um ID com cadastro inválido.
        validarDadosUsuario(nome, idade, cpf, email);

        if (usuarios.buscarPorCpf(cpf) != null) {
            throw new IllegalArgumentException("Este CPF já está cadastrado.");
        }

        Usuario usuario = new Usuario(
                nome.trim(), idade, cpf.trim(), email.trim(), tipo
        );
        usuarios.salvar(usuario);

        return usuario;
    }

    public List<Usuario> listarUsuarios() {
        return usuarios.listar();
    }

    public Usuario buscarUsuarioPorId(String id) {
        return usuarios.buscar(id);
    }

    public Usuario buscarUsuarioPorCpf(String cpf) {
        return usuarios.buscarPorCpf(cpf);
    }

    public void atualizarUsuario(
            String id,
            String nome,
            int idade,
            String cpf,
            String email,
            TipoUsuario tipo
    ) {
        Usuario usuario = usuarios.buscarObrigatorio(id);

        if (!usuario.isAtivo()) {
            throw new IllegalStateException("Este usuário está inativo.");
        }

        validarDadosUsuario(nome, idade, cpf, email);

        Usuario donoDoCpf = usuarios.buscarPorCpf(cpf);

        if (donoDoCpf != null && donoDoCpf != usuario) {
            throw new IllegalArgumentException(
                    "Outro usuário já está cadastrado com esse CPF."
            );
        }

        usuario.setTipo(tipo);
        usuario.setNome(nome.trim());
        usuario.setIdade(idade);
        usuario.setCpf(cpf.trim());
        usuario.setEmail(email.trim());
        usuarios.atualizar(usuario.getId(), usuario);
    }

    public void desativarUsuario(String id) {
        Usuario usuario = usuarios.buscarObrigatorio(id);

        if (emprestimos.usuarioTemEmprestimoAtivo(usuario.getId())) {
            throw new IllegalStateException(
                    "Não é possível desativar usuário com empréstimo ativo."
            );
        }

        usuarios.excluir(id);
    }

    // ===== MATERIAIS =====

    public void cadastrarMaterial(MaterialAcervo material) {
        if (material == null) {
            throw new IllegalArgumentException("Material inválido.");
        }

        if (materiais.buscar(material.getCodigo()) != null) {
            throw new IllegalArgumentException(
                    "Já existe material cadastrado com esse código."
            );
        }

        materiais.salvar(material);
    }

    public List<MaterialAcervo> listarMateriais() {
        return materiais.listar();
    }

    public MaterialAcervo buscarMaterialPorCodigo(String codigo) {
        return materiais.buscar(codigo);
    }

    public List<MaterialAcervo> buscarMateriaisPorTitulo(String titulo) {
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("Informe um título para a busca.");
        }
        return materiais.buscarPorTitulo(titulo);
    }

    public void atualizarLivro(Livro livro, String titulo, String autor) {
        livro.atualizar(titulo, autor);
        materiais.atualizar(livro.getCodigo(), livro);
    }

    public void atualizarRevista(
            Revista revista,
            String titulo,
            String editora,
            String edicao
    ) {
        revista.atualizar(titulo, editora, edicao);
        materiais.atualizar(revista.getCodigo(), revista);
    }

    public void atualizarMidiaDigital(
            MidiaDigital midia,
            String titulo,
            String formato,
            String endereco
    ) {
        midia.atualizar(titulo, formato, endereco);
        materiais.atualizar(midia.getCodigo(), midia);
    }

    public void desativarMaterial(String codigo) {
        materiais.excluir(codigo);
    }

    // ===== EMPRÉSTIMOS =====

    public Emprestimo realizarEmprestimo(String idUsuario, String codigoMaterial) {
        Usuario usuario = usuarios.buscarObrigatorio(idUsuario);
        MaterialAcervo material = materiais.buscarObrigatorio(codigoMaterial);

        // As regras do empréstimo são verificadas pela própria classe Emprestimo.
        Emprestimo emprestimo = new Emprestimo(usuario, material);
        emprestimos.salvar(emprestimo);

        return emprestimo;
    }

    public List<Emprestimo> listarEmprestimos() {
        return emprestimos.listar();
    }

    public Emprestimo buscarEmprestimoPorId(String id) {
        return emprestimos.buscar(id);
    }

    public Emprestimo renovarEmprestimo(String id) {
        Emprestimo emprestimo = emprestimos.buscarObrigatorio(id);
        emprestimo.renovar();
        emprestimos.atualizar(id, emprestimo);
        return emprestimo;
    }

    public Emprestimo devolverEmprestimo(String id) {
        Emprestimo emprestimo = emprestimos.buscarObrigatorio(id);
        emprestimo.devolver();
        emprestimos.atualizar(id, emprestimo);
        return emprestimo;
    }

    public void cancelarEmprestimo(String id) {
        emprestimos.excluir(id);
    }

    // ===== VALIDAÇÕES =====

    // Pessoa é uma classe anêmica: suas regras ficam aqui.
    private void validarDadosUsuario(
            String nome,
            int idade,
            String cpf,
            String email
    ) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome é obrigatório.");
        }

        if (idade <= 0) {
            throw new IllegalArgumentException(
                    "A idade deve ser maior que zero."
            );
        }

        if (cpf == null || !cpf.replaceAll("[^0-9]", "").matches("\\d{11}")) {
            throw new IllegalArgumentException(
                    "O CPF deve conter 11 dígitos."
            );
        }

        if (email == null
                || !email.trim().matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {
            throw new IllegalArgumentException("E-mail inválido.");
        }
    }
}
