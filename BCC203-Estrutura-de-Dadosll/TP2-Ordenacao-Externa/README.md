# 💿 Ordenação Externa em C — Intercalação Balanceada e Quicksort Externo

Implementação e análise experimental de algoritmos de **Ordenação Externa** em linguagem C aplicados à ordenação de grandes volumes de registros em memória secundária. Desenvolvido como **Trabalho Prático II** da disciplina de **Estruturas de Dados II (BCC203)** no Departamento de Computação (DECOM) da **Universidade Federal de Ouro Preto (UFOP)**.

---

## 🎯 Objetivo do Trabalho Prático

O projeto visa implementar e avaliar comparativamente o custo computacional e de entrada/saída (I/O) de três estratégias clássicas de ordenação externa sob restrição rígida de memória interna:

1. **Intercalação Balanceada de Vários Caminhos ($2f$ fitas):** Utiliza **seleção por substituição** para geração inicial dos blocos ordenados (*runs*), operando com memória interna limitada a **10 registros** e **20 fitas** externas (10 fitas de entrada e 10 fitas de saída a cada fase de intercalação)[cite: 13].
2. **Intercalação Balanceada de Vários Caminhos ($f+1$ fitas):** Utiliza **seleção por substituição** para geração dos blocos iniciais, operando com memória interna limitada a **19 registros** e **20 fitas** externas (19 fitas de entrada e 1 fita de saída por fase)[cite: 13].
3. **Quicksort Externo:** Adaptação do particionamento recursivo para arquivos em disco utilizando área de pivôs em memória principal limitada a **10 registros** e ponteiros de leitura/escrita nas extremidades do arquivo[cite: 13].

### Métricas de Desempenho Instrumentadas

Cada execução contabiliza e exibe automaticamente quatro indicadores experimentais[cite: 13]:
* **Transferências de Leitura:** Total de registros lidos da memória secundária para a memória principal[cite: 13].
* **Transferências de Escrita:** Total de registros gravados da memória principal para a memória secundária[cite: 13].
* **Comparações de Chave:** Número total de comparações realizadas sobre o campo de ordenação (`nota`)[cite: 13].
* **Tempo de Execução:** Tempo total decorrido entre o início e o término da ordenação[cite: 13].

---

## 📂 Estrutura dos Dados (`PROVAO.TXT`)

Os experimentos operam sobre a base de dados real do **Provão (2003)** contendo **471.705 registros** de alunos, ordenados de forma **ascendente pelo campo `nota`**[cite: 13].

| Campo | Tipo | Colunas no Arquivo Texto | Descrição |
| :--- | :--- | :---: | :--- |
| `inscricao` | `long int` | `1 – 8` | Número de inscrição do candidato |
| `nota` | `double` / `float` | `10 – 14` | Nota obtida ($0.0$ a $100.0$) — **chave de ordenação** |
| `estado` | `char[3]` | `16 – 17` | Sigla da Unidade Federativa (UF) |
| `cidade` | `char[51]` | `19 – 68` | Município do candidato |
| `curso` | `char[31]` | `70 – 99` | Nome do curso de graduação[cite: 13] |

### Cenários Experimentais
* **Volumes ($n$):** `100`, `200`, `2.000`, `20.000`, `200.000` e `471.705` registros[cite: 13].
* **Disposições Iniciais:**
  * `1`: Arquivo previamente ordenado **ascendentemente** pelas notas[cite: 14];
  * `2`: Arquivo previamente ordenado **descendentemente** pelas notas[cite: 14];
  * `3`: Arquivo **desordenado aleatoriamente** (disposição original de `PROVAO.TXT`)[cite: 13, 14].

---


===========================================================
# COMO COMPILAR:
#   make          -> Compila os arquivos .c e gera o executavel "ordena"
#
# COMO EXECUTAR:
#   ./ordena <metodo> <quantidade> <situacao> [-P]
#     <metodo>    : 1 (Intercalacao 2f) | 2 (Intercalacao f+1) | 3 (Quicksort Ext.)
#     <quantidade>: 1 a 471705 registros
#     <situacao>  : 1 (Ascendente) | 2 (Descendente) | 3 (Aleatorio)
#     [-P]        : (Opcional) Imprime registros antes e depois da ordenacao
#
#   Exemplo: ./ordena 1 2000 3
#   Ou rode: make run (executa um teste padrao: ./ordena 1 100 3 -P)

