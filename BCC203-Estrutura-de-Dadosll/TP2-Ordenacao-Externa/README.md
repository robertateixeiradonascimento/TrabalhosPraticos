# 💿 Ordenação Externa em C — Intercalação Balanceada e Quicksort Externo

Implementação e análise experimental de algoritmos de **Ordenação Externa** em linguagem C aplicados à ordenação de grandes volumes de registros em memória secundária. Desenvolvido como **Trabalho Prático II** da disciplina de **Estruturas de Dados II (BCC203)** no Departamento de Computação (DECOM) da **Universidade Federal de Ouro Preto (UFOP)**.

---

## 🎯 Objetivo do Trabalho Prático

O projeto visa implementar e avaliar comparativamente o custo computacional e de entrada/saída (I/O) de três estratégias clássicas de ordenação externa sob restrição rígida de memória interna:

1. **Intercalação Balanceada de Vários Caminhos ($2f$ fitas):** Utiliza **seleção por substituição** para geração inicial dos blocos ordenados (*runs*), operando com memória interna limitada a **10 registros** e **20 fitas** externas (10 fitas de entrada e 10 fitas de saída a cada fase de intercalação).
2. **Intercalação Balanceada de Vários Caminhos ($f+1$ fitas):** Utiliza **seleção por substituição** para geração dos blocos iniciais, operando com memória interna limitada a **19 registros** e **20 fitas** externas (19 fitas de entrada e 1 fita de saída por fase).
3. **Quicksort Externo:** Adaptação do particionamento recursivo para arquivos em disco utilizando área de pivôs em memória principal limitada a **10 registros** e ponteiros de leitura/escrita nas extremidades do arquivo.

### Métricas de Desempenho Instrumentadas

Cada execução contabiliza e exibe automaticamente quatro indicadores experimentais:
- **Transferências de Leitura:** Total de registros lidos da memória secundária para a memória principal.
- **Transferências de Escrita:** Total de registros gravados da memória principal para a memória secundária.
- **Comparações de Chave:** Número total de comparações realizadas sobre o campo de ordenação (`nota`).
- **Tempo de Execução:** Tempo total decorrido entre o início e o término da ordenação.

---

## 📂 Estrutura dos Dados (`PROVAO.TXT`)

Os experimentos operam sobre a base de dados real do **Provão (2003)** contendo **471.705 registros** de alunos, ordenados de forma **ascendente pelo campo `nota`**.

| Campo | Tipo | Colunas no Arquivo Texto | Descrição |
| :--- | :--- | :---: | :--- |
| `inscricao` | `long int` | `1 – 8` | Número de inscrição do candidato |
| `nota` | `double` / `float` | `10 – 14` | Nota obtida ($0.0$ a $100.0$) — **chave de ordenação** |
| `estado` | `char[3]` | `16 – 17` | Sigla da Unidade Federativa (UF) |
| `cidade` | `char[51]` | `19 – 68` | Município do candidato |
| `curso` | `char[31]` | `70 – 99` | Nome do curso de graduação |

### Cenários Experimentais
- **Volumes ($n$):** `100`, `200`, `2.000`, `20.000`, `200.000` e `471.705` registros.
- **Disposições Iniciais:**
  - `1`: Arquivo previamente ordenado **ascendentemente** pelas notas;
  - `2`: Arquivo previamente ordenado **descendentemente** pelas notas;
  - `3`: Arquivo **desordenado aleatoriamente** (disposição original de `PROVAO.TXT`).

---

## 🚀 Como Compilar e Executar

### 1. Executando dentro da pasta do trabalho
Acesse o diretório do projeto, compile com `make` e execute o binário gerado (`ordena`) passando os parâmetros desejados:

```bash
cd BCC203-Estrutura-de-Dados-II/TP2-Ordenacao-Externa
make
./ordena <metodo> <quantidade> <situacao> [-P]
```

*(Nota: certifique-se de que o arquivo `PROVAO.TXT` esteja presente no diretório de execução antes de rodar o programa.)*

### 2. Executando pela raiz do repositório (`TrabalhosPraticos`)
Caso já tenha compilado os projetos na raiz com `make`, também é possível rodar o teste padrão diretamente pelo `Makefile` mestre:

```bash
make run-bcc203-tp2
```

### Parâmetros da Linha de Comando

| Parâmetro | Descrição | Valores Aceitos |
| :--- | :--- | :--- |
| **`<metodo>`** | Algoritmo de ordenação externa | `1` — Intercalação 2f<br>`2` — Intercalação f+1<br>`3` — Quicksort Externo |
| **`<quantidade>`** | Número de registros a serem ordenados | `1` a `471705` |
| **`<situacao>`** | Ordenação inicial dos dados de entrada | `1` — Ascendente<br>`2` — Descendente<br>`3` — Aleatório |
| **`[-P]`** | *(Opcional)* Exibe os registros antes e depois da ordenação | `-P` |

### Exemplos de Uso e Comandos Auxiliares

| Comando | Descrição |
| :--- | :--- |
| `./ordena 1 2000 3` | Execução personalizada (Intercalação 2f, 2000 registros, entrada aleatória) |
| `make` | Compila os arquivos `.c` e gera o executável `ordena` |
| `make run` | Executa o teste rápido padrão (`./ordena 1 100 3 -P`) |
| `make clean` | Remove os arquivos objeto (`.o`), binários temporários e o executável `ordena` |