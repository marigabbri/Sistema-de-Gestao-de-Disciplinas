# Sistema de Gestão de Disciplinas

## Descrição

Este projeto foi desenvolvido com o objetivo de aplicar conceitos fundamentais de **Programação Orientada a Objetos (POO)** em Java, como encapsulamento, agregação, composição e organização de classes.

O sistema simula o gerenciamento de uma disciplina acadêmica, permitindo cadastrar alunos, criar avaliações e adicionar questões a essas avaliações. A estrutura foi modelada para representar de forma clara as relações entre os objetos envolvidos no contexto acadêmico.

## Estrutura do Projeto

O sistema é composto pelas seguintes classes:

### Aluno

Representa um aluno matriculado em uma disciplina.

**Atributos:**

* `id`
* `nome`
* `ra` (Registro Acadêmico)
* `curso`

Os objetos dessa classe são independentes e podem existir fora da disciplina.

---

### Questao

Representa uma questão pertencente a uma avaliação.

**Atributos:**

* `numero`
* `enunciado`
* `valor`

Cada questão é criada e associada diretamente a uma avaliação.

---

### Avaliacao

Representa uma avaliação aplicada dentro da disciplina.

**Atributos:**

* `id`
* `nome`
* `ArrayList<Questao>`

Uma avaliação é composta por várias questões. Caso a avaliação deixe de existir, suas questões também deixam de fazer sentido no sistema.

**Método principal:**

* `adicionarQuestao(int num, String texto, float peso)`

Esse método cria uma nova questão e a adiciona à avaliação.

---

### Disciplina

Classe principal responsável por gerenciar alunos e avaliações.

**Atributos:**

* `id`
* `nome`
* `professor`
* `ArrayList<Aluno>`
* `ArrayList<Avaliacao>`

#### Relacionamentos implementados

**Agregação**

* `matricularAluno(Aluno a)`
* A disciplina apenas mantém referência aos alunos, que continuam existindo independentemente dela.

**Composição**

* `criarAvaliacao(int id, String nome)`
* As avaliações são criadas dentro da disciplina e fazem parte dela.

---

### TestaAcademico

Classe responsável por executar e testar o funcionamento do sistema.

No método `main`, são realizados os seguintes passos:

1. Criação de dois alunos.
2. Criação de uma disciplina.
3. Matrícula dos alunos na disciplina.
4. Criação de uma avaliação chamada **Prova Semestral**.
5. Adição de três questões na avaliação.
6. Impressão da disciplina utilizando `toString()`, exibindo toda a estrutura do sistema.

---

## Exemplo de Funcionamento

Ao executar o programa, o sistema exibe no console uma representação completa da disciplina, incluindo:

* dados da disciplina
* alunos matriculados
* avaliações criadas
* questões pertencentes a cada avaliação

Essa saída permite visualizar a estrutura hierárquica entre os objetos.

---

## Tecnologias Utilizadas

* Java
* IntelliJ IDEA
* Programação Orientada a Objetos
* Estruturas de dados com `ArrayList`

---

## Objetivo Acadêmico

Este projeto foi desenvolvido como exercício prático para consolidar conceitos de:

* modelagem de classes
* encapsulamento
* agregação
* composição
* organização de projetos em Java

A proposta foi simular um cenário simples de gerenciamento acadêmico utilizando boas práticas de programação orientada a objetos.
