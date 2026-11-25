package br.com.sistemabiblioteca.domain;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class Emprestimo {

    private static final int PRAZO_EM_DIAS = 7;
    private static final int LIMITE_RENOVACOES = 2;
    private static final double MULTA_POR_DIA = 2.0;
    private static final DateTimeFormatter FORMATO_DATA =
            DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private static int contador = 0;

    private final String id;
    private final Usuario usuario;
    private final MaterialAcervo material;
    private final LocalDate dataEmprestimo;

    private LocalDate dataDevolucaoPrevista;
    private LocalDate dataDevolucaoReal;
    private StatusEmprestimo status;
    private int renovacoes;

    public Emprestimo(Usuario usuario, MaterialAcervo material) {
        if (usuario == null || material == null) {
            throw new IllegalArgumentException(
                    "Empréstimo exige usuário e material válidos."
            );
        }

        if (!usuario.isAtivo()) {
            throw new IllegalStateException("Este usuário está inativo.");
        }

        // Lança exceção se o material estiver inativo ou já emprestado.
        material.emprestar();

        contador++;
        this.id = String.format("EMP-%03d", contador);
        this.usuario = usuario;
        this.material = material;
        this.dataEmprestimo = LocalDate.now();
        this.dataDevolucaoPrevista = dataEmprestimo.plusDays(PRAZO_EM_DIAS);
        this.status = StatusEmprestimo.ATIVO;
        this.renovacoes = 0;
    }

    public String getId() {
        return id;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public MaterialAcervo getMaterial() {
        return material;
    }

    public LocalDate getDataEmprestimo() {
        return dataEmprestimo;
    }

    public LocalDate getDataDevolucaoPrevista() {
        return dataDevolucaoPrevista;
    }

    public LocalDate getDataDevolucaoReal() {
        return dataDevolucaoReal;
    }

    public StatusEmprestimo getStatus() {
        return status;
    }

    public int getRenovacoes() {
        return renovacoes;
    }

    public boolean isAtivo() {
        return status == StatusEmprestimo.ATIVO;
    }

    public boolean isAtrasado() {
        return isAtivo() && LocalDate.now().isAfter(dataDevolucaoPrevista);
    }

    // Ativo: multa acumulada até hoje. Devolvido: multa até a devolução.
    public double getMulta() {
        if (status == StatusEmprestimo.CANCELADO) {
            return 0.0;
        }

        LocalDate dataFinal = isAtivo() ? LocalDate.now() : dataDevolucaoReal;
        long diasAtraso = ChronoUnit.DAYS.between(dataDevolucaoPrevista, dataFinal);

        return Math.max(0L, diasAtraso) * MULTA_POR_DIA;
    }

    public void renovar() {
        validarAtivo();

        if (isAtrasado()) {
            throw new IllegalStateException(
                    "Não é possível renovar um empréstimo atrasado."
            );
        }

        if (renovacoes >= LIMITE_RENOVACOES) {
            throw new IllegalStateException(
                    "Limite de " + LIMITE_RENOVACOES + " renovações atingido."
            );
        }

        renovacoes++;
        dataDevolucaoPrevista = dataDevolucaoPrevista.plusDays(PRAZO_EM_DIAS);
    }

    public void devolver() {
        validarAtivo();

        dataDevolucaoReal = LocalDate.now();
        status = StatusEmprestimo.DEVOLVIDO;
        material.devolver();
    }

    public void cancelar() {
        validarAtivo();

        // Impede usar o cancelamento para fugir da multa.
        if (isAtrasado()) {
            throw new IllegalStateException(
                    "Empréstimo atrasado não pode ser cancelado. Registre a devolução."
            );
        }

        status = StatusEmprestimo.CANCELADO;
        material.devolver();
    }

    private void validarAtivo() {
        if (status == StatusEmprestimo.DEVOLVIDO) {
            throw new IllegalStateException("Este empréstimo já foi devolvido.");
        }

        if (status == StatusEmprestimo.CANCELADO) {
            throw new IllegalStateException("Este empréstimo foi cancelado.");
        }
    }

    @Override
    public String toString() {
        String situacao = isAtrasado() ? "ATRASADO" : status.toString();

        String texto = id
                + " | Usuário: " + usuario.getNome() + " (" + usuario.getId() + ")"
                + " | Material: " + material.getTitulo()
                + " | Emprestado em: " + dataEmprestimo.format(FORMATO_DATA)
                + " | Devolução prevista: " + dataDevolucaoPrevista.format(FORMATO_DATA);

        if (dataDevolucaoReal != null) {
            texto += " | Devolvido em: " + dataDevolucaoReal.format(FORMATO_DATA);
        }

        return texto
                + " | Renovações: " + renovacoes
                + " | Situação: " + situacao
                + " | Multa: R$ " + String.format("%.2f", getMulta());
    }
}
