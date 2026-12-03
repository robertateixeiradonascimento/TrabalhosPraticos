# 🧩 Sumplete — Motor de Lógica e Persistência em C

Implementação em linha de comando (CLI) do jogo de raciocínio lógico **Sumplete**, desenvolvida em C como Trabalho Prático da disciplina de **Introdução à Programação (BCC201)** no Departamento de Computação (DECOM) da **Universidade Federal de Ouro Preto (UFOP)**.

---

## 🎯 Problema e Modelagem Computacional

O **Sumplete** é um problema de decisão e restrição linear sobre matrizes: dada uma matriz $A \in \{1, \dots, 9\}^{N \times N}$ e vetores alvo $L \in \mathbb{N}^N$ (linhas) e $C \in \mathbb{N}^N$ (colunas), o objetivo consiste em determinar uma matriz de seleção binária $X \in \{0, 1\}^{N \times N}$ tal que:

$$\sum_{j=1}^{N} A_{i,j} \cdot X_{i,j} = L_i \quad \forall i \in \{1, \dots, N\} \qquad \text{e} \qquad \sum_{i=1}^{N} A_{i,j} \cdot X_{i,j} = C_j \quad \forall j \in \{1, \dots, N\}$$

Para garantir que toda instância gerada possua solução válida em tempo $O(N^2)$, o sistema constrói a instância de forma **construtiva**: gera inicialmente os valores de $A$ e o gabarito binário $S \in \{0, 1\}^{N \times N}$ e deriva $L$ e $C$ diretamente a partir das entradas ativas de $S$.

---

## 🏗️ Arquitetura e Decisões de Engenharia

O projeto foi estruturado sob rigoroso controle de recursos e legibilidade, aplicando fundamentos essenciais de computação:

- **Gerenciamento Dinâmico de Memória ($O(N^2)$):** Alocação sob demanda de três matrizes dinâmicas (`tabela`, `solucao`, `removidoouadicionado`) e dois vetores de restrições (`somalinha`, `somacoluna`) via `malloc`/`calloc`, dimensionados conforme o nível escolhido ($N \in \{3, 5, 7\}$). Inclui rotina dedicada (`liberarMemoria`) para desalocação integral e prevenção de vazamentos de memória (*memory leaks*), validada com **Valgrind**.
- **Encapsulamento de Estado (`struct`):** Concentração de todo o contexto da execução na estrutura `Sumplete` e dos registros de desempenho na estrutura `Ranking`, mantendo a separação clara entre lógica de estado, E/S em disco e renderização.
- **Serialização e Persistência Determinística:** Protocolo próprio baseado em arquivos texto (`.sum` e `sumplete.rnk`) capaz de salvar e reconstruir o estado exato de uma partida interrompida, preservando inclusive o tempo de execução acumulado.
- **Cronometragem em Tempo Real:** Medição precisa com `struct timeval` e `gettimeofday` (`<sys/time.h>`), contabilizando apenas o tempo efetivo de resolução entre pausas e salvamentos.
- **Interface CLI com Unicode e ANSI:** Renderização tabular em terminal utilizando caracteres *Box Drawing* e códigos de escape ANSI para feedback visual imediato das restrições satisfeitas ou descartadas.

---

## ⚙️ Protocolo de Persistência

### 1. Estado da Partida (`<arquivo>.sum`)

A serialização grava apenas as informações essenciais para reconstruir o estado de forma compacta e validável durante o carregamento (`carregarJogo`):

1. **Dimensão ($N$):** Tamanho da grade (`3`, `5` ou `7`), validado na leitura contra corrupção de arquivo.
2. **Matriz de Valores ($A$):** $N \times N$ inteiros correspondentes à grade gerada.
3. **Vetores Alvo ($L$ e $C$):** $N$ somas de linha seguidas de $N$ somas de coluna.
4. **Compressão Esparsa do Gabarito ($S$):** Quantidade $k$ de células descartadas ($S_{i,j} = 0$) seguida de suas $k$ coordenadas `(linha, coluna)` em base zero. Na leitura, $S$ é inicializada com `1` e apenas essas coordenadas são zeradas.
5. **Histórico de Jogadas:** Quantidade $m$ de células alteradas pelo usuário, seguidas de tuplas `<ação> <linha> <coluna>`, onde `'a'` representa inclusão (`1`) e `'r'` representa remoção (`0`).
6. **Metadados da Sessão:** Identificador do jogador (sanitizado sem espaços) e tempo decorrido (`double` em segundos).

### 2. Placar Ordenado (`sumplete.rnk`)

Mantém os **10 melhores tempos** em ordem crescente. A cada vitória, o novo registro é inserido em um buffer de tamanho $11$, ordenado por tempo de conclusão e persistido mantendo apenas o *Top 10*.

---

## 🕹️ Comandos Disponíveis

| Comando | Parâmetros | Descrição |
| :--- | :--- | :--- |
| `novo` | — | Inicia nova partida (`F`: $3\times 3$, `M`: $5\times 5$, `D`: $7\times 7$). |
| `adicionar` | `<lin> <col>` | Inclui a célula `(lin, col)` na soma (destaque em **verde**). |
| `remover` | `<lin> <col>` | Exclui a célula `(lin, col)` da soma (destaque em **vermelho**). |
| `dica` | — | Revela a primeira célula pertencente à solução ainda não marcada. |
| `resolver` | — | Aplica o gabarito completo ao tabuleiro e encerra a partida. |
| `salvar` | `<nome>` | Exporta o estado atual e o tempo acumulado para `<nome>.sum`. |
| `carregar` | `<nome>` | Restaura uma partida salva a partir de `<nome>.sum`. |
| `ranking` | — | Exibe os 10 melhores tempos salvos em `sumplete.rnk`. |
| `ajuda` / `sair` | — | Lista os comandos ou encerra o programa com opção de salvamento. |

---

## 🚀 Como Compilar e Executar

### 1. Executando dentro da pasta do trabalho
Acesse o diretório do projeto, compile com `make` e execute o binário gerado (`tp_exec`):

```bash
cd BCC201-Introducao-a-Programaacao
make
./tp_exec
```

### 2. Executando pela raiz do repositório (`TrabalhosPraticos`)
Caso já tenha compilado os projetos na raiz com `make`, também é possível executar diretamente usando o atalho do `Makefile` mestre:

```bash
make run-bcc201
```

### 3. Comandos auxiliares (`Makefile` local)

| Comando | Descrição |
| :--- | :--- |
| `make` | Compila os arquivos `.c` e gera o executável `tp_exec` |
| `make run` | Compila (se necessário) e executa `./tp_exec` |
| `make valgrind` | Executa o jogo sob o Valgrind para verificar vazamentos de memória |
| `make clean` | Remove os arquivos objeto (`.o`) e o executável `tp_exec` |