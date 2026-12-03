# 🌳 Avaliador de Expressões Aritméticas — Árvore Binária de Expressão em C

Implementação em linguagem C de um analisador sintático e avaliador de expressões aritméticas inteiras baseado em **Árvores Binárias de Expressão (Abstract Syntax Trees)** e **Tipos Abstratos de Dados (TADs)**. Desenvolvido como **Trabalho Prático III (TP III)** da disciplina de **Estruturas de Dados I (BCC202)** no Departamento de Computação (DECOM) da **Universidade Federal de Ouro Preto (UFOP)**.

---

## 🎯 Problema e Modelagem Computacional

Diferente de calculadoras sequenciais simples, a avaliação de expressões aritméticas compostas exige o respeito rigoroso à **precedência de operadores**, **associatividade** e **agrupamento por parênteses**.

Neste projeto, cada expressão é modelada hierarquicamente através de uma **Árvore Binária (`Expr`)**, onde:
- **Nós internos** armazenam operadores binários (`+`, `-`, `*`, `/`), cujos filhos esquerdo e direito correspondem às subexpressões operandos;
- **Nós folha** armazenam os operandos numéricos inteiros (incluindo tratamento de sinais unários como `-3`);
- **Precedência e Parênteses** são resolvidos estruturalmente durante a construção da árvore (`criarExpr`), fazendo com que operações de menor precedência (`+`, `-`) fiquem mais próximas da raiz e subexpressões entre parênteses ou de maior precedência (`*`, `/`) ocupem níveis mais profundos.
- **Avaliação Pós-Ordem (`avaliaExpr`):** A resolução da expressão ocorre por meio de um percurso recursivo em pós-ordem (*esquerda $\rightarrow$ direita $\rightarrow$ raiz*), avaliando subárvores antes de aplicar o operador do nó corrente e tratando exceções aritméticas como **divisão por zero**.

---

## 🏗️ Arquitetura e Modularização

O projeto segue o encapsulamento estrito de TAD em C, dividindo interface, implementação e rotina principal em três arquivos:

- **`aluno.h`**: Declaração do TAD `Expr` (ponteiro opaco), códigos de status/erro e protótipos das operações públicas.
- **`aluno.c`**: Implementação da construção recursiva da árvore sintática, avaliação em pós-ordem com tratamento de divisão por zero e desalocação completa dos nós.
- **`tp.c`**: Módulo principal responsável exclusivamente pela leitura das expressões via `stdin`, tratamento dos retornos de erro do TAD e impressão dos resultados.

### Operações Principais do TAD `Expr`

| Função | Descrição |
| :--- | :--- |
| `criarExpr` | Realiza o *parsing* da string da expressão aritmética e constrói dinamicamente a árvore binária correspondente, respeitando parênteses e precedência de operadores. |
| `avaliaExpr` | Percorre recursivamente a árvore em pós-ordem para calcular o resultado inteiro da expressão, sinalizando erro caso ocorra divisão por zero. |
| `destroiExpr` | Libera recursivamente em pós-ordem toda a memória alocada pelos nós da árvore (`free`), garantindo zero *memory leaks*. |

---

## 🚀 Como Compilar e Executar

### 1. Executando dentro da pasta do trabalho
Acesse o diretório do projeto, compile com `make` e execute o binário gerado (`tp_exec`), podendo digitar as expressões diretamente no terminal ou redirecionar um arquivo de entrada via `stdin`:

```bash
cd BCC202-Estrutura-de-Dados-I/TP3-Arvore-de-Expressao-Aritmetica
make
./tp_exec < entrada.txt
```

### 2. Executando pela raiz do repositório (`TrabalhosPraticos`)
Caso já tenha compilado os projetos na raiz com `make`, também é possível executar diretamente usando o atalho do `Makefile` mestre:

```bash
make run-bcc202-tp3
```

### 3. Comandos auxiliares (`Makefile` local)

| Comando | Descrição |
| :--- | :--- |
| `make` | Compila os arquivos `.c` e gera o executável `tp_exec` |
| `make run` | Compila (se necessário) e executa `./tp_exec` |
| `make valgrind` | Executa o programa sob o Valgrind para verificar vazamentos de memória |
| `make clean` | Remove os arquivos objeto (`.o`) e o executável `tp_exec` |

---

## 📥 Exemplo de Execução

A entrada padrão (`stdin`) recebe um inteiro $N$ indicando a quantidade de expressões a serem avaliadas, seguido de $N$ linhas contendo cada expressão aritmética (suportando `+`, `-`, `*`, `/`, parênteses e números negativos):

**Entrada (`stdin`):**
```text
5
2+3*4
(2+3)*4
2/(4-(2+2))
4/2-5*2
-3+7
```

**Saída esperada:**
```text
14
20
Erro: divisao por zero.
-8
4
```