# E1CCB - Árvores 2026

Implementação de uma Árvore Binária de Busca em Java com inserção, percursos pré-ordem, em-ordem, pós-ordem e remoção de elementos.

A implementação foi baseada na estrutura do repositório original da disciplina, mantendo as classes principais:

- `No.java`
- `ArvoreBinaria.java`
- `Main.java`

## Como executar

Pelo terminal, dentro da pasta do projeto:

```bash
javac src/*.java
java -cp src Main
```

O arquivo `Main.java` contém testes demonstrando:

- remoção de nó folha;
- remoção de nó com um filho;
- remoção de nó com dois filhos;
- exibição da árvore em pré-ordem, em-ordem e pós-ordem.

## Funcionalidade de remoção

A classe `ArvoreBinaria` possui o método público:

```java
public boolean remover(Integer conteudo)
```

Esse método retorna:

- `true`, caso o elemento tenha sido encontrado e removido;
- `false`, caso o elemento não exista na árvore ou o valor informado seja `null`.

A remoção foi implementada de forma a tratar os três casos exigidos:

### 1. Remoção de nó folha

Um nó folha é aquele que não possui filho à esquerda nem filho à direita.

Nesse caso, a remoção é direta: o método retorna `null` para a posição ocupada por esse nó, fazendo com que o pai deixe de apontar para ele.

Exemplo no código:

```java
if (atual.getEsquerda() == null && atual.getDireita() == null) {
    return new ResultadoRemocao(null, true);
}
```

### 2. Remoção de nó com um filho

Quando o nó possui apenas um filho, o nó removido é substituído diretamente por esse filho.

Se o nó removido tiver apenas filho à direita, o retorno será o filho da direita. Se tiver apenas filho à esquerda, o retorno será o filho da esquerda.

Exemplo no código:

```java
if (atual.getEsquerda() == null) {
    return new ResultadoRemocao(atual.getDireita(), true);
}

if (atual.getDireita() == null) {
    return new ResultadoRemocao(atual.getEsquerda(), true);
}
```

Isso preserva a propriedade da Árvore Binária de Busca, pois o único filho já está posicionado corretamente em relação aos valores da subárvore.

### 3. Remoção de nó com dois filhos

Para nós com dois filhos, foi utilizado o método do **sucessor em ordem**, também chamado de **menor dos maiores**.

O sucessor em ordem é o menor valor existente na subárvore direita do nó que será removido.

Na implementação, esse valor é localizado pelo método:

```java
private No encontrarMenor(No no)
```

Depois que o sucessor é encontrado, o conteúdo do nó a ser removido é substituído pelo conteúdo do sucessor. Em seguida, o sucessor é removido da subárvore direita.

Trecho principal:

```java
No sucessor = encontrarMenor(atual.getDireita());
atual.setConteudo(sucessor.getConteudo());

ResultadoRemocao resultado = removerRecursivo(atual.getDireita(), sucessor.getConteudo());
atual.setDireita(resultado.no);
```

## Método escolhido para nós com dois filhos

O método escolhido foi o **sucessor em ordem**, ou seja, o **menor valor da subárvore direita**.

Esse método foi escolhido porque mantém a propriedade fundamental da Árvore Binária de Busca: todos os valores menores ficam à esquerda e todos os valores maiores ficam à direita.

Ao substituir o valor removido pelo menor valor da subárvore direita, garantimos que:

- o novo valor ainda é maior que todos os valores da subárvore esquerda;
- o novo valor é o menor possível entre os valores maiores que o nó removido;
- a alteração estrutural fica concentrada na subárvore direita, onde o sucessor originalmente estava.

A escolha pelo sucessor também facilita a explicação e a implementação, pois basta caminhar para a direita uma vez e depois seguir sempre para a esquerda até encontrar o menor nó daquela subárvore.

## Justificativa da implementação recursiva

A remoção foi implementada de forma **recursiva**.

Essa escolha foi feita porque uma árvore binária é uma estrutura naturalmente recursiva: cada nó possui uma subárvore esquerda e uma subárvore direita, que também podem ser tratadas como árvores menores.

Na remoção, a recursão ajuda em dois pontos principais:

1. **Busca pelo elemento**: a cada chamada, o algoritmo decide se deve continuar pela esquerda ou pela direita, de acordo com o valor procurado.
2. **Reconexão da árvore**: após remover um nó, a chamada recursiva retorna qual nó deve ocupar aquela posição. Assim, o pai consegue atualizar sua referência esquerda ou direita sem necessidade de controlar manualmente vários ponteiros auxiliares.

Exemplo:

```java
ResultadoRemocao resultado = removerRecursivo(atual.getEsquerda(), conteudo);
atual.setEsquerda(resultado.no);
```

Esse formato deixa claro que a subárvore esquerda pode ter mudado após a remoção, e por isso o ponteiro esquerdo do nó atual precisa receber o novo retorno.

Uma solução iterativa também seria possível, mas exigiria manter referências explícitas para o nó atual, seu pai e o lado do vínculo que deveria ser atualizado. Como a implementação original já utiliza métodos recursivos nos percursos da árvore, a remoção recursiva mantém coerência com o estilo usado na navegação da estrutura.

## Observação sobre a raiz

Na implementação entregue, a raiz vazia foi representada como `null`, em vez de criar um nó com conteúdo `null`.

Essa decisão evita comparações com valores nulos durante inserção, remoção e percursos, deixando a árvore em um estado mais simples:

- árvore vazia: `raiz == null`;
- árvore com elementos: `raiz` aponta para um nó válido.

## Estrutura dos arquivos

```text
.
├── README.md
├── E1CCBArvores.iml
├── .gitignore
└── src
    ├── ArvoreBinaria.java
    ├── Main.java
    └── No.java
```

## Exemplo de saída esperada

A saída pode variar conforme os elementos inseridos ou removidos, mas o exemplo do `Main.java` demonstra a árvore ordenada após cada remoção usando o percurso em ordem.

Como o percurso em ordem de uma Árvore Binária de Busca imprime os elementos em ordem crescente, ele foi usado como principal forma de validação visual após cada remoção.
