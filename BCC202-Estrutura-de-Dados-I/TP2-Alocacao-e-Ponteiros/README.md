# 🧠 Simulador de Alocação de Memória (First-Fit) — Listas Encadeadas e Ordenação em C

Implementação em linguagem C de um simulador de gerenciamento dinâmico de memória de Sistema Operacional baseado na estratégia gulosa **First-Fit**, utilizando **Tipos Abstratos de Dados (TADs)**, listas encadeadas de blocos livres e simulação orientada a eventos. Desenvolvido como **Trabalho Prático II (TP II)** da disciplina de **Estruturas de Dados I (BCC202)** no Departamento de Computação (DECOM) da **Universidade Federal de Ouro Preto (UFOP)**.

---

## 🎯 Problema e Modelagem Computacional

Em sistemas operacionais multiprogramados, a alocação dinâmica de memória exige o controle contínuo das lacunas livres disponíveis entre processos ativos. Neste simulador:

- **Memória Inicial:** Representada como uma lista encadeada contendo inicialmente um único bloco livre contínuo $[0, M_{\text{total}})$, onde $M_{\text{total}} = \sum_{i=0}^{N-1} \text{Tam}_i$ é a soma dos tamanhos de todos os $N$ processos da instância.
- **Estratégia Gulosa (*First-Fit*):** Ao processar uma requisição de alocação de tamanho $\text{Tam}$, percorre-se a lista de blocos livres a partir do início até encontrar o **primeiro intervalo** com capacidade suficiente ($\text{fim} - \text{início} \ge \text{Tam}$), alocando o processo no endereço inicial desse bloco e ajustando (ou removendo) o espaço livre restante.
- **Desalocação e Coalescência:** Quando um processo encerra sua execução, o espaço ocupado retorna à lista de intervalos livres e quaisquer blocos adjacentes são fundidos em um único bloco contínuo para mitigar a fragmentação externa.
- **Ordenação Cronológica de Eventos:** Cada processo gera dois eventos (`ALOCAR` no instante $A$ e `DESALOCAR` no instante $D$). Os eventos são ordenados cronologicamente; em caso de empate no instante de tempo, **eventos de desalocação possuem prioridade** sobre eventos de alocação.

---

## 🏗️ Arquitetura e Modularização

O projeto segue a separação entre especificação de interface e implementação em três arquivos principais:

- **`aluno.h`**: Definição dos TADs (`Processo`, `Evento`, `Intervalo`) e assinaturas das operações públicas.
- **`aluno.c`**: Implementação das listas encadeadas, algoritmo de ordenação de eventos, heurística *First-Fit* e rotina de fusão de blocos contíguos.
- **`tp.c`**: Módulo principal responsável pela leitura dos casos de teste via `stdin`, invocação das operações e impressão do log de alocações.

### Operações Principais dos TADs

| Função | Descrição |
| :--- | :--- |
| `ordena_eventos` | Ordena cronologicamente a lista de eventos de alocação e desalocação (com critério de desempate priorizando `DESALOCAR` sobre `ALOCAR`). |
| `first_fit` | Percorre a lista encadeada de intervalos livres e seleciona o primeiro bloco capaz de acomodar o processo requisitante. |
| `alocar_processo` | Registra o endereço base atribuído ao processo e atualiza o intervalo livre correspondente na lista de memória. |
| `desalocar_processo` | Libera a região ocupada pelo processo ao atingir seu instante de término $D$, reinserindo o intervalo livre na lista. |
| `juntar_intervalos` | Percorre os blocos livres após uma desalocação e unifica intervalos contíguos em um único segmento contínuo. |

---

## 🚀 Como Compilar e Executar

### 1. Executando dentro da pasta do trabalho
Acesse o diretório do projeto, compile com `make` e execute o binário gerado (`tp_exec`), podendo redirecionar um arquivo de entrada via `stdin`:

```bash
cd BCC202-Estrutura-de-Dados-I/TP2-Alocacao-e-Ponteiros
make
./tp_exec < entrada.txt
```

### 2. Executando pela raiz do repositório (`TrabalhosPraticos`)
Caso já tenha compilado os projetos na raiz com `make`, também é possível executar diretamente usando o atalho do `Makefile` mestre:

```bash
make run-bcc202-tp2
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

A entrada padrão (`stdin`) recebe um inteiro $N$ indicando a quantidade de processos, seguido de $N$ linhas contendo os três valores `A D Tam` (instante de alocação, instante de desalocação e tamanho ocupado):

**Entrada (`stdin`):**
```text
5
1 10 10
3 6 5
4 5 9
12 12 7
5 11 9
```

**Saída esperada:**
```text
Processo 0 alocado na posição 0
Processo 1 alocado na posição 10
Processo 2 alocado na posição 15
Processo 3 alocado na posição 10
Processo 4 alocado na posição 22
```