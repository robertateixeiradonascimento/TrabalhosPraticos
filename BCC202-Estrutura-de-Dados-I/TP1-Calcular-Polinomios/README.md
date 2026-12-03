# 📈 Análise de Polinômios — TAD, Alocação Dinâmica e Recursão em C

Implementação em linguagem C de um **Tipo Abstrato de Dados (TAD)** para representação, derivação simbólica e análise de comportamento de funções polinomiais em intervalos reais. Desenvolvido como **Trabalho Prático I (TP I)** da disciplina de **Estruturas de Dados I (BCC202)** no Departamento de Computação (DECOM) da **Universidade Federal de Ouro Preto (UFOP)**.

---

## 🎯 Problema e Modelagem Matemática

Dado um polinômio de grau $n$ definido na forma:

$$P(x) = a_n x^n + a_{n-1} x^{n-1} + \dots + a_2 x^2 + a_1 x + a_0$$

O sistema realiza o estudo da variação da função em um intervalo fechado $[a, b]$ por meio do sinal de sua derivada primeira $P'(x)$, percorrendo o domínio com passo discreto $\Delta x = 0.1$:

- **Crescimento ($P'(x) > 0$):** Subintervalos onde a função apresenta inclinação positiva.
- **Decrescimento ($P'(x) < 0$):** Subintervalos onde a função apresenta inclinação negativa.
- **Pontos de Transição ($P'(x) = 0$ ou mudança de sinal):** Pontos críticos exatos ou subintervalos de largura $0.1$ onde ocorre inversão monotônica.

---

## 🏗️ Arquitetura e Modularização

O projeto segue o padrão de encapsulamento de TAD com separação estrita entre interface e implementação em três arquivos:

- **`aluno.h`**: Especificação da interface pública do TAD `Polinomio`, tipos opacos/estruturas e protótipos das operações.
- **`aluno.c`**: Implementação das operações de manipulação algébrica, gerenciamento de memória e varredura recursiva.
- **`tp.c`**: Módulo principal responsável exclusivamente pela leitura da entrada padrão (`stdin`), invocação das operações do TAD e formatação rigorosa da saída.

### Operações Principais do TAD

| Função | Descrição |
| :--- | :--- |
| `criarPolinomio` | Aloca dinamicamente a estrutura do TAD `Polinomio` e seus termos. |
| `destroiPolinomio` | Libera integralmente a memória alocada para o polinômio e sua derivada (`free`). |
| `avaliarPolinomio` | Calcula o valor numérico de $P(x)$ ou $P'(x)$ para um ponto $x \in \mathbb{R}$. |
| `derivarPolinomio` | Constrói simbolicamente um novo TAD `Polinomio` correspondente a $P'(x)$. |
| `analisarPolinomio` | Percorre **recursivamente** o intervalo $[a, b]$ com passo `0.1`, identificando intervalos de crescimento, decrescimento e pontos de transição. |

---

## 🚀 Como Compilar e Executar

### 1. Executando dentro da pasta do trabalho
Acesse o diretório do projeto, compile com `make` e execute o binário gerado (`tp_exec`):

```bash
cd BCC202-Estrutura-de-Dados-I/TP1-Calcular-Polinomios
make
./tp_exec
```

### 2. Executando pela raiz do repositório (`TrabalhosPraticos`)
Caso já tenha compilado os projetos na raiz com `make`, também é possível executar diretamente usando o atalho do `Makefile` mestre:

```bash
make run-bcc202-tp1
```

### 3. Comandos auxiliares (`Makefile` local)

| Comando | Descrição |
| :--- | :--- |
| `make` | Compila os arquivos `.c` e gera o executável `tp_exec` |
| `make run` | Compila (se necessário) e executa `./tp_exec` |
| `make clean` | Remove os arquivos objeto (`.o`) e o executável `tp_exec` |