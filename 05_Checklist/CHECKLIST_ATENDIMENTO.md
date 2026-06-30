# Checklist de atendimento - ED04 Engenharia Reversa

## Integrantes

- Isabella Louzado da Silva
- Luiz Felipe Lamas Mishima
- Marco Antonio Clemente
- Mateus Mendes dos Santos
- Miguel Oscar Silva Rodrigues de Souza
- Rafael de Castro Costa
- Tiago dos Santos Macedo

## 1. Escolha de um sistema Java

Atendido.

Sistema escolhido: `Biblioteca Swing Simples`.

Tecnologias:

- Java
- Swing
- Armazenamento em memoria com `ArrayList`
- Sem Maven, Gradle, banco de dados ou dependencias externas

## 2. Analise e descoberta do sistema

Atendido.

Foram identificados:

- Funcionalidade principal: cadastro, listagem, remocao e resumo de livros.
- Estrutura geral do projeto: pacotes `app`, `ui`, `service`, `repository` e `model`.
- Classes existentes: 7 classes/interfaces principais.
- Pacotes utilizados: 5 pacotes principais.
- Relacionamentos entre classes: heranca, implementacao, associacao e dependencia.
- Dependencias externas: nenhuma, apenas biblioteca padrao do Java.
- Fluxo basico de execucao: `App -> CadastroLivroFrame -> BibliotecaService -> Repositorio/LivroRepository -> Livro`.

## 3. Recuperacao da arquitetura

Atendido.

Arquitetura identificada:

- Arquitetura em camadas simples.
- Camada de apresentacao: `ui`.
- Camada de servico/regra de negocio: `service`.
- Camada de repositorio: `repository`.
- Camada de modelo/dominio: `model`.
- Pacote de inicializacao: `app`.

## 4. Diagramas UML

Atendido.

Arquivos:

- `diagramas/diagrama_classes_melhorado.png`
- `diagramas/diagrama_classes.drawio`
- `diagramas/diagrama_pacotes.png`
- `diagramas/diagrama_pacotes.drawio`

O diagrama de classes representa:

- Classes principais.
- Heranca: `Livro` herda de `ItemBiblioteca`.
- Interface: `Repositorio<T>`.
- Implementacao: `LivroRepository` implementa `Repositorio<Livro>`.
- Associacao/dependencia: `CadastroLivroFrame` usa `BibliotecaService`; `BibliotecaService` depende de `Repositorio<Livro>`.
- Agregacao/armazenamento: `LivroRepository` armazena uma lista de `Livro`.

## 5. Relatorio tecnico

Atendido.

Arquivo:

- `entrega/Relatorio_Engenharia_Reversa_Biblioteca_Swing.pdf`

O relatorio contem:

- Introducao.
- Descricao do sistema.
- Processo de investigacao.
- Arquitetura recuperada.
- Analise da arquitetura.
- Conclusao.

## 6. Evidencias e capturas de tela

Atendido.

Foram separados prints da IDE mostrando:

- Estrutura do projeto.
- Classe `App`.
- Classe `Livro`.
- Classe `ItemBiblioteca`.
- Classe `LivroRepository`.
- Classe `BibliotecaService`.
- Classe `CadastroLivroFrame`.
- Tela do sistema em execucao.
- Diagrama de classes.

## 7. Observacao para entrega

Enviar a pasta `ENTREGA_FINAL_BIBLIOTECA` ou compactar essa pasta em `.zip`.
