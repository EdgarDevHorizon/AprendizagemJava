# Sistema de Biblioteca (console)

Sistema de gerenciamento de biblioteca em **Java puro**, executado no terminal, para praticar programação orientada a objetos.

## Funcionalidades

1. Cadastrar livro (título, autor e ano)
2. Listar livros, com status *Disponível* ou *Emprestado*
3. Emprestar livro
4. Devolver livro
5. Sair

## Conceitos aplicados

- Encapsulamento (atributos privados com getters e setters)
- Separação de responsabilidades em classes (`Books`, `Biblioteca`, `Main`)
- Coleções (`ArrayList`)
- Validação de entradas e tratamento de `NumberFormatException`
- `try-with-resources` para fechar o `Scanner`

## Como executar

Pré-requisito: JDK 17 ou superior.

```bash
cd biblioteca
javac *.java
java Main
```
