# Trabalhos Práticos - Ciência da Computação (UFOP)

Repositório dedicado ao armazenamento e organização dos Trabalhos Práticos (TPs) desenvolvidos ao longo do curso de Ciência da Computação na Universidade Federal de Ouro Preto (UFOP).

---

## 📚 Estrutura das Disciplinas

### 🔹 BCC138 - Programação Orientada a Objetos
Desenvolvimento de software aplicando os pilares do paradigma orientado a objetos em C++ e Java (abstração, herança, classes abstratas, polimorfismo, encapsulamento, coleções, downcasting, tratamento de exceções e interface gráfica).
- **TP1 - Simulador de Batalhas**: Protótipo de jogo de simulação de estratégia de guerra em C++ com STL, estruturado com hierarquia de unidades (`Infantaria`, `Veiculo`, `Aeronave`), gerenciamento de exércitos, confrontos de ida e volta, tabela de classificação e ranking de destruições.
- **TP2 - Sistema de E-commerce em Java**: Loja virtual com interface gráfica em Java Swing, autenticação por perfis (Administrador e Cliente), gerenciamento de catálogo (produtos físicos e digitais com regras próprias de frete e estoque), carrinho de compras, múltiplas formas de pagamento (Pix, Cartão de Crédito e Boleto) e controle completo do ciclo de vida e cancelamento de pedidos.

### 🔹 BCC201 - Introdução à Programação
Projetos e exercícios introdutórios focados na construção de lógica de programação e algoritmos básicos.
- **TP - Jogo Sumplete**: Implementação do jogo de lógica Sumplete em C, com alocação dinâmica de memória, manipulação de matrizes e persistência de dados.

### 🔹 BCC202 - Estruturas de Dados I
Estudo e implementação de estruturas de dados lineares e não-lineares, alocação dinâmica de memória e manipulação de ponteiros em C.
- **TP1 - Calculadora de Polinômios**: Operações e manipulação de expressões polinomiais.
- **TP2 - Alocação Dinâmica e Memória**: Exercícios práticos de gestão de memória e ponteiros.
- **TP3 - Árvore de Expressão Aritmética**: Construção e avaliação de expressões matemáticas através de árvores binárias.

### 🔹 BCC203 - Estruturas de Dados II
Algoritmos de ordenação em memória secundária, pesquisa externa e árvores de busca balanceadas.
- **TP1 - Pesquisa Externa**: Métodos de acesso indexado, árvores B / B* e análise de desempenho em memória secundária.
- **TP2 - Ordenação Externa**: Implementação e análise comparativa em C entre Intercalação Balanceada de Vários Caminhos (`2f` e `f+1` fitas com seleção por substituição) e Quicksort Externo.

---

## 🛠️ Tecnologias e Ferramentas

- **Linguagens:** C, C++, Java
- **Compiladores & Ferramentas:** GCC, JDK / Java Swing, GHC / GHCup, Makefiles, Valgrind
- **Ambiente de Desenvolvimento:** Visual Studio Code, Windows Subsystem for Linux (WSL Ubuntu), Git & GitHub

---

## 🚀 Como Acessar os Projetos

O repositório conta com um **`Makefile` mestre** na raiz que automatiza a compilação e a execução dos trabalhos integrados, além de Makefiles individuais e documentações detalhadas dentro de cada subdiretório.

1. **Clonar o repositório e entrar na raiz:**
   ```bash
   git clone https://github.com/robertateixeiradonascimento/TrabalhosPraticos.git
   cd TrabalhosPraticos
   ```

2. **Compilar todos os projetos (na raiz do repositório):**
   ```bash
   make
   ```

3. **Executar um projeto específico (exemplo com o TP3 de BCC202):**
   ```bash
   make run-bcc202-tp3
   ```

4. **BCC203 (TP2 - Ordenação Externa):** este projeto deve ser compilado e executado manualmente, pois depende de um arquivo de entrada específico:
   ```bash
   cd BCC203-Estruturas-de-DadosII/TP2-Ordenacao-Externa
   make
   ./ordena <metodo> <quantidade> <situacao> [-P]
   ```

   **Parâmetros:**

   | Parâmetro      | Descrição |
   | :------------- | :-------- |
   | `<metodo>`     | Método de ordenação externa a ser executado (veja abaixo) |
   | `<quantidade>` | Quantidade de registros (alunos) a serem ordenados (veja abaixo) |
   | `<situacao>`   | Situação da ordem inicial dos registros (veja abaixo) |
   | `[-P]`         | (Opcional) Quando informado, apresenta na tela os dados dos alunos antes da ordenação e o resultado da ordenação realizada |

   **Valores de `<metodo>`:**
   - `1`: Intercalação balanceada de vários caminhos com `2f` fitas.
   - `2`: Intercalação balanceada de vários caminhos com `f+1` fitas.
   - `3`: Quicksort externo.

   **Valores de `<quantidade>`** (definidos no trabalho):
   - Valores entre `1` e `471705`

   **Valores de `<situacao>`:**
   - `1`: arquivo ordenado ascendentemente pelas notas.
   - `2`: arquivo ordenado descendentemente pelas notas.
   - `3`: arquivo desordenado aleatoriamente pelas notas.

   **Exemplo de execução:**
   ```bash
   ./ordena 3 2000 3 -P
   ```

### Outros atalhos disponíveis na raiz

| Comando                | Ação                                                    |
| :--------------------- | :------------------------------------------------------ |
| `make run-bcc138-tp1`  | Executa o Simulador de Batalhas em C++ (BCC138 - TP1)   |
| `make run-bcc138-tp2`  | Executa a Loja Virtual em Java (BCC138 - TP2)           |
| `make run-bcc201`      | Executa o Jogo Sumplete (BCC201)                        |
| `make run-bcc202-tp1`  | Executa a Calculadora de Polinômios (BCC202 - TP1)      |
| `make run-bcc202-tp2`  | Executa Alocação Dinâmica e Memória (BCC202 - TP2)      |
| `make run-bcc202-tp3`  | Executa a Árvore de Expressão Aritmética (BCC202 - TP3) |
| `make clean`           | Remove todos os binários e arquivos objeto gerados      |