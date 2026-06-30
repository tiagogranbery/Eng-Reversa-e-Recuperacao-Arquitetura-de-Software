# Passos para explorar o sistema

## 1. Abrir o projeto

Abra a pasta `biblioteca-swing-simples` na sua IDE.

## 2. Entender a ordem de execucao

Comece por `App.java`.
Ele e o ponto de entrada e cria os objetos principais:

1. `LivroRepository`
2. `BibliotecaService`
3. `CadastroLivroFrame`

## 3. Entender o modelo

Abra `ItemBiblioteca.java` e depois `Livro.java`.
Aqui aparece heranca:

`Livro` herda de `ItemBiblioteca`.

## 4. Entender a persistencia em memoria

Abra `Repositorio.java` e `LivroRepository.java`.
Aqui aparece uma interface e sua implementacao.

## 5. Entender as regras de negocio

Abra `BibliotecaService.java`.
Essa classe valida dados, cria livros, lista livros e remove livros.

## 6. Entender a interface

Abra `CadastroLivroFrame.java`.
Essa classe cria a tela Swing, campos, botoes e tabela.

## 7. Executar

No terminal, dentro da pasta `biblioteca-swing-simples`, rode:

```powershell
javac -d out src\br\edu\biblioteca\app\App.java src\br\edu\biblioteca\model\*.java src\br\edu\biblioteca\repository\*.java src\br\edu\biblioteca\service\*.java src\br\edu\biblioteca\ui\*.java
java -cp out br.edu.biblioteca.app.App
```

