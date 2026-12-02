# Sistema de Gestão de Biblioteca

Trabalho da disciplina de Fundamentos de Orientação a Objetos.

Sistema de console, em Java com Maven, para gerenciar o acervo de uma biblioteca
(livros, revistas e mídias digitais), seus usuários (alunos, professores e
comunidade) e os empréstimos, devoluções e multas por atraso.

**Integrante:** Pedro Araújo

## Como executar

Requisitos: Java 17 ou superior e Maven.

```bash
mvn clean package
java -jar target/sistema_Biblioteca-1.0-SNAPSHOT.jar
```

Ou execute a classe `Main` pela IDE. Os dados ficam em memória e são perdidos ao
encerrar o programa.

## CRUD

| Operação | Pessoas | Acervo | Empréstimos |
|---|---|---|---|
| Cadastro | Cadastrar | Cadastrar | Realizar empréstimo |
| Listagem | Listar | Listar | Listar |
| Busca | Por ID ou CPF | Por código ou título | Por ID |
| Atualização | Atualizar | Atualizar | Renovar / devolver |
| Remoção (lógica) | Desativar | Desativar | Cancelar |

## Classe anêmica e classe rica

- **Anêmica: `Pessoa`.** Possui apenas atributos, getters e setters. As validações
  ficam fora dela, na classe `Biblioteca`.
- **Rica: `Emprestimo`.** Protege o próprio estado (sem setters) e contém as regras
  de negócio: prazo, renovação, devolução, cancelamento e cálculo da multa.

## Conceitos de orientação a objetos

- **Encapsulamento:** atributos privados; a disponibilidade do material só muda
  por meio de um empréstimo.
- **Herança:** `Livro`, `Revista` e `MidiaDigital` estendem `MaterialAcervo`;
  `Usuario` estende `Pessoa`.
- **Abstração:** classe abstrata `MaterialAcervo` e interface `Crud<T>`.
- **Polimorfismo:** `getTipo()` e `getDetalhes()` são implementados por cada tipo
  de material.

## Regras de negócio

- Prazo de 7 dias, com até 2 renovações de 7 dias cada.
- Multa de R$ 2,00 por dia de atraso.
- Empréstimo atrasado não pode ser renovado nem cancelado.
- Usuário com empréstimo ativo e material emprestado não podem ser desativados.
- Registros inativos não podem ser alterados nem usados em empréstimos.
- CPF e código do material não podem se repetir.

## Estrutura

```
br.com.sistemabiblioteca
├── Main          ponto de entrada
├── components    menus e leitura de dados
├── domain        entidades e regras de negócio
├── interfaces    interface genérica Crud<T>
└── repository    armazenamento em memória, implementa Crud<T>
```
