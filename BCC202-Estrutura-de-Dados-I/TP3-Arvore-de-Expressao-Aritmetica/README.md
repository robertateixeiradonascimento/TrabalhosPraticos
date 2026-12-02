# 🌳 Avaliador de Expressões Aritméticas — Árvore Binária de Expressão em C

Implementação em linguagem C de um analisador sintático e avaliador de expressões aritméticas inteiras baseado em **Árvores Binárias de Expressão (Abstract Syntax Trees)** e **Tipos Abstratos de Dados (TADs)**. Desenvolvido como **Trabalho Prático III (TP III)** da disciplina de **Estruturas de Dados I (BCC202)** no Departamento de Computação (DECOM) da **Universidade Federal de Ouro Preto (UFOP)**[cite: 9, 10, 11].

---

## 🎯 Problema e Modelagem Computacional

Diferente de calculadoras sequenciais simples, a avaliação de expressões aritméticas compostas exige o respeito rigoroso à **precedência de operadores**, **associatividade** e **agrupamento por parênteses**[cite: 10].

Neste projeto, cada expressão é modelada hierarquicamente através de uma **Árvore Binária (`Expr`)**, onde:
* **Nós internos** armazenam operadores binários (`+`, `-`, `*`, `/`), cujos filhos esquerdo e direito correspondem às subexpressões operandos;
* **Nós folha** armazenam os operandos numéricos inteiros (incluindo tratamento de sinais unários como `-3`);
* **Precedência e Parênteses** são resolvidos estruturalmente durante a construção da árvore (`criarExpr`), fazendo com que operações de menor precedência (`+`, `-`) fiquem mais próximas da raiz e subexpressões entre parênteses ou de maior precedência (`*`, `/`) ocupem níveis mais profundos.
* **Avaliação Pós-Ordem (`avaliaExpr`):** A resolução da expressão ocorre por meio de um percurso recursivo em pós-ordem (*esquerda $\rightarrow$ direita $\rightarrow$ raiz*), avaliando subárvores antes de aplicar o operador do nó corrente e tratando exceções aritméticas como **divisão por zero**[cite: 11].

---

## 🏗️ Arquitetura e Modularização

O projeto segue o encapsulamento estrito de TAD em C, dividindo interface, implementação e rotina principal em três arquivos:

* **`aluno.h`**: Declaração do TAD `Expr` (ponteiro opaco), códigos de status/erro e protótipos das operações públicas[cite: 9, 11].
* **`aluno.c`**: Implementação da construção recursiva da árvore sintática, avaliação em pós-ordem com tratamento de divisão por zero e desalocação completa dos nós[cite: 11].
* **`tp.c`**: Módulo principal responsável exclusivamente pela leitura das expressões via `stdin`, tratamento dos retornos de erro do TAD e impressão dos resultados[cite: 11].

### Operações Principais do TAD `Expr`

| Função | Descrição |
| :--- | :--- |
| `criarExpr` | Realiza o *parsing* da string da expressão aritmética e constrói dinamicamente a árvore binária correspondente, respeitando parênteses e precedência de operadores[cite: 10, 11]. |
| `avaliaExpr` | Percorre recursivamente a árvore em pós-ordem para calcular o resultado inteiro da expressão, sinalizando erro caso ocorra divisão por zero[cite: 11]. |
| `destroiExpr` | Libera recursivamente em pós-ordem toda a memória alocada pelos nós da árvore (`free`), garantindo zero *memory leaks*[cite: 10, 11]. |

---

## ⚙️ Compilação e Verificação de Memória

O projeto foi configurado para compilar sem *warnings* sob as diretivas padrão de avaliação e garantir a liberação integral da memória dinâmica via **Valgrind**[cite: 10, 12]:

```bash
# Compilação modular (padrão de avaliação)
gcc -c aluno.c -Wall
gcc -c tp.c -Wall
gcc aluno.o tp.o -o exe

# Execução com redirecionamento de caso de teste
./exe < casoteste.in

# Verificação de vazamento de memória (memory leaks)
gcc -g -o exe *.c -Wall
valgrind --leak-check=full -s ./exe < casoteste.in