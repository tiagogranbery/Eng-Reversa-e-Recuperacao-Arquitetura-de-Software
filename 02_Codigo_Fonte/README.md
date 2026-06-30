# Biblioteca Swing Simples

Sistema Java didatico para cadastro de livros em uma biblioteca.

## Objetivo

Este projeto foi criado para estudo de engenharia reversa e recuperacao da arquitetura.
Ele usa apenas Java padrao e Swing, sem Maven, Gradle ou banco de dados.

## Funcionalidades

- Cadastrar livros com titulo, autor, ano e categoria.
- Listar os livros cadastrados em uma tabela.
- Remover o livro selecionado.
- Limpar os campos do formulario.
- Exibir estatisticas simples da biblioteca.

## Como executar

Abra um terminal na pasta `biblioteca-swing-simples` e rode:

```powershell
javac -d out src\br\edu\biblioteca\app\App.java src\br\edu\biblioteca\model\*.java src\br\edu\biblioteca\repository\*.java src\br\edu\biblioteca\service\*.java src\br\edu\biblioteca\ui\*.java
java -cp out br.edu.biblioteca.app.App
```

## Estrutura

- `app`: ponto de entrada da aplicacao.
- `ui`: interface grafica Swing.
- `service`: regras de cadastro e consulta.
- `repository`: armazenamento em memoria.
- `model`: classes de dominio.

