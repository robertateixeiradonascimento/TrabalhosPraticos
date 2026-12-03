# ⚔️ Simulador de Batalhas e Estratégia — Programação Orientada a Objetos em C++

Implementação em linguagem **C++** (com uso da STL) de um protótipo de jogo de simulação de estratégia de guerra — inspirado em títulos como *Warhammer 40k*, *Age of Empires* e *Starcraft* — estruturado por meio de **abstração, herança, polimorfismo e classes abstratas**. Desenvolvido como **Trabalho Prático I (TP I)** da disciplina de **Programação Orientada a Objetos (BCC138)** no Departamento de Computação (DECOM) da **Universidade Federal de Ouro Preto (UFOP)**.

---

## 🎯 Problema e Modelagem Computacional

O sistema simula o gerenciamento de exércitos e o desenrolar de uma campanha militar com confrontos de ida e volta, onde o jogador assume o papel de comandante e o software resolve os combates entre as tropas.

A modelagem orientada a objetos organiza as entidades através de relações de **herança (*é-um*)** e **composição/dependência**:

- **Hierarquia de Unidades (`Unidade`):** Classe base abstrata que define o registro de destruições (`destruicoes`) e a interface polimórfica `getPoderAtaque()`. Suas subclasses (**`Infantaria`**, **`Veiculo`** e **`Aeronave`**) inicializam atributos específicos com valores aleatórios e sobrescrevem o cálculo do poder de ataque (escala de `0` a `100`):
  - **Infantaria:** `((poderAtaque * 5) + (forca * 3) + (velocidade * 2)) / 10`
  - **Veículo:** `((poderAtaque * 5) + (blindagem * 4) + (potenciaDeFogo * 1)) / 10`
  - **Aeronave:** `((poderAtaque * 5) + (manobrabilidade * 3) + (alcance * 2)) / 10`
- **Exércitos (`Exercito`):** Gerenciam o nome da tropa, o histórico acumulado de vitórias, empates e derrotas, e um vetor dinâmico (`std::vector<Unidade*>`) composto por **5 unidades** (2 de infantaria, 2 veículos e 1 aeronave).
- **Batalhas (`Batalha` e `Date`):** Encapsulam um confronto entre dois exércitos em uma data específica (`Date`). A cada batalha, os poderes de ataque das unidades são sorteados novamente e o exército com a maior soma vence o duelo.
- **Campanha (`Campanha`):** Orquestra a simulação completa das batalhas de ida e volta, gera a tabela de classificação (exibida em tela ou exportada para arquivo) e identifica a unidade com o maior número de destruições.

---

## 🏗️ Arquitetura e Modularização

O projeto separa estritamente a declaração de interfaces (`.h`) e suas respectivas implementações (`.cpp`), utilizando `std::vector`, `std::string` e gerenciamento explícito de memória via destrutores:

- **`Unidade.h` / `Unidade.cpp`**: Classe base das tropas, armazenando `poderAtaque`, `destruicoes` e o método `somaDestruicao()`.
- **`Infantaria.h` / `Infantaria.cpp`**: Subclasse de `Unidade` com atributos `forca` e `velocidade`.
- **`Veiculo.h` / `Veiculo.cpp`**: Subclasse de `Unidade` com atributos `blindagem` e `potenciaDeFogo`.
- **`Aeronave.h` / `Aeronave.cpp`**: Subclasse de `Unidade` com atributos `manobrabilidade` e `alcance`.
- **`Exercito.h` / `Exercito.cpp`**: Agregação das unidades do exército e contabilização de resultados.
- **`Date.h` / `Date.cpp`**: Estrutura auxiliar para representação e formatação de datas (`formatarData()`).
- **`Batalha.h` / `Batalha.cpp`**: Lógica de ataque (`ataqueExercitoA()`, `ataqueExercitoB()`) e apuração do placar do confronto.
- **`Campanha.h` / `Campanha.cpp`**: Gerenciamento do conjunto de batalhas, tabela de posições e ranking de destruições.
- **`main.cpp`**: Ponto de entrada responsável por instanciar exércitos, unidades e executar a campanha.

### Principais Operações das Classes

| Classe | Método | Descrição |
| :--- | :--- | :--- |
| `Unidade` | `getPoderAtaque()` | Método polimórfico sobrescrito pelas subclasses para calcular o poder de ataque ponderado (`0` a `100`). |
| `Unidade` | `somaDestruicao()` | Incrementa o contador individual de unidades oponentes destruídas em combate. |
| `Exercito` | `adicionarUnidade()` | Insere um ponteiro de `Unidade` na composição do exército. |
| `Exercito` | `getResultados()` | Retorna o resumo formatado (`Vitórias: X, Empates: Y, Derrotas: Z`). |
| `Batalha` | `getResultado()` | Retorna o placar do confronto no formato `Nome do Exército A XxY Nome do Exército B`. |
| `Campanha` | `simularBatalhas()` | Executa os confrontos de ida e volta entre os exércitos participantes. |
| `Campanha` | `gerarTabelaDePosicoes()` | Exibe no terminal ou salva em arquivo a classificação geral dos exércitos. |
| `Campanha` | `mostrarUnidadeMaisDestrutiva()` | Identifica e exibe a unidade com maior número de destruições acumuladas na campanha. |

---

## 🚀 Como Compilar e Executar

### 1. Executando dentro da pasta do trabalho
Acesse o diretório do projeto, compile com `make` (utilizando `g++` sem *warnings*) e execute o binário gerado:

```bash
cd BCC138-Programacao-Orientada-a-Objetos/TP1-Simulador-de-Batalhas
make
./tp_exec

### 2. Executando pela raiz do repositório (`TrabalhosPraticos`)
Caso já tenha compilado os projetos na raiz com `make`, também é possível abrir a interface gráfica diretamente usando o atalho do `Makefile` mestre:

```bash
make run-bcc138-tp1
```
