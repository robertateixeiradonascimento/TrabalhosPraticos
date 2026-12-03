# Sistema de Loja Virtual (POO em Java)

Aplicação desktop desenvolvida em Java com interface gráfica **Java Swing**, aplicando conceitos de Programação Orientada a Objetos (herança, polimorfismo, encapsulamento, classes abstratas, exceções personalizadas e arquitetura em camadas).

---

## 1. Usuários Pré-cadastrados (Credenciais de Teste)

Ao iniciar o sistema, a classe `controle.Loja` carrega automaticamente um administrador e três clientes na memória para facilitar os testes e a apresentação.

### Administrador
Tem permissão para cadastrar, alterar e remover produtos, além de gerenciar o status de todos os pedidos e visualizar o relatório geral de faturamento e estoque.

| ID | Nome Completo | Login | Senha |
| :--- | :--- | :--- | :--- |
| `1001` | Ada Lovelace | `Ada@gmail.com` | `1843` |

### Clientes
Podem navegar pelo catálogo, gerenciar o carrinho de compras, escolher formas de pagamento (Pix, Cartão de Crédito ou Boleto), finalizar pedidos e cancelar compras pendentes.

| ID | Nome Completo | Login | Senha | CPF | Endereço |
| :--- | :--- | :--- | :--- | :--- | :--- |
| `110` | Roberta Nascimento | `roberta21@gmail.com` | `1313` | `112343` | Rua Oswaldo Cruz, 19 |
| `1010` | Carol Shaw | `Shaw@gmail.com` | `1970` | `121212` | Rua River Raid, 3 |
| `1011` | Hedy Lamarr | `Hedy@gmail.com` | `1914` | `343434` | Rua Salto de Frêquencia, 41 |

---

## 2. Catálogo Inicial de Produtos

O sistema distingue **Produtos Físicos** (possuem controle real de estoque e peso utilizado no cálculo de frete) e **Produtos Digitais** (possuem link para download, estoque ilimitado e não geram custo de frete).

| Código | Nome | Tipo | Preço (R$) | Estoque / Detalhes |
| :--- | :--- | :--- | :--- | :--- |
| `132` | Broche | Físico | R$ 15,00 | 100 un. \| Peso: 1,0 kg |
| `133` | Caneca | Físico | R$ 35,00 | 20 un. \| Peso: 0,4 kg |
| `134` | Fone de ouvido | Físico | R$ 120,00 | 8 un. \| Peso: 0,3 kg |
| `135` | Mochila | Físico | R$ 250,00 | 6 un. \| Peso: 0,9 kg |
| `201` | E-book (*A Hora da Estrela*) | Digital | R$ 28,90 | Ilimitado \| 5,2 MB |
| `202` | Curso de POO | Digital | R$ 199,90 | Ilimitado \| 850,0 MB |
| `203` | Pacote de wallpapers | Digital | R$ 9,90 | Ilimitado \| 120,5 MB |

---

## 3. Pedidos Iniciais Registrados

Para demonstrar todos os estados possíveis de um pedido logo na abertura do sistema, 5 pedidos são gerados automaticamente na inicialização:

1. **Cliente `roberta21@gmail`:** 2 Broches via **Pix** — Status: `FINALIZADO`
2. **Cliente `roberta21@gmail`:** 1 E-book + 1 Curso de POO via **Cartão (4x)** — Status: `FINALIZADO`
3. **Cliente `rpg@gmail`:** 1 Mochila + 2 Canecas via **Cartão (6x)** (subtotal >= R$ 300,00 $\rightarrow$ frete grátis) — Status: `CONFIRMADO`
4. **Cliente `rpg@gmail`:** 1 Fone de ouvido via **Boleto** — Status: `AGUARDANDO_PAGAMENTO`
5. **Cliente `ana@gmail`:** 1 Caneca + 1 Pacote de wallpapers via **Pix** — Status: `CANCELADO` *(itens devolvidos ao estoque)*

---

## 4. Arquitetura e Regras de Negócio

Os códigos-fonte estão localizados no diretório **`src/`**, organizados em quatro pacotes principais:

- **`modelo`:** Entidades e regras centrais (`Usuario`, `Cliente`, `Administrador`, `Produto`, `ProdutoFisico`, `ProdutoDigital`, `Carrinho`, `ItemCarrinho`, `Pagamento`, `PagamentoPix`, `PagamentoCartao`, `PagamentoBoleto`, `Pedido` e `StatusPedido`).
- **`controle`:** Classe `Loja`, responsável por centralizar os dados em memória, autenticar usuários, validar permissões e coordenar as operações entre a interface e o modelo.
- **`excecoes`:** Exceções personalizadas (`AutenticacaoException`, `DadosInvalidosException`, `EstoqueInsuficienteException`, `ParcelasInvalidasException` e `OperacaoInvalidaException`).
- **`visao`:** Telas gráficas desenvolvidas em Swing (`TelaLogin`, `TelaCadastroCliente`, `TelaCliente` e `TelaAdministrador`).

### Destaques Técnicos
- **Máquina de Estados do Pedido:** Um pedido sempre nasce em `AGUARDANDO_PAGAMENTO` e reserva o estoque apenas uma vez (`estoqueBaixado`). Pagamentos via Pix e Cartão avançam imediatamente para `CONFIRMADO`, enquanto Boletos aguardam confirmação do administrador. Pedidos `FINALIZADO` ou `CANCELADO` não podem ser alterados nem cancelados novamente, evitando inconsistências no estoque.
- **Polimorfismo e Regras de Cálculo:** O frete é calculado considerando apenas itens do tipo `ProdutoFisico` (com isenção automática para compras a partir de R$ 300,00), e o valor final varia conforme a subclasse de `Pagamento` selecionada (desconto no Pix, parcelamento no Cartão).

---

## 5. Como Compilar e Executar

### 1. Executando dentro da pasta do trabalho
Acesse o diretório do projeto (`BCC138-Programacao-Orientada-a-Objetos`), compile os arquivos de `src/` com `make` e execute o lançador gerado (`tp_exec`):

```bash
cd BCC138-Programacao-Orientada-a-Objetos
make
./tp_exec
```

*(Caso prefira compilar e rodar manualmente sem o `Makefile`, utilize `javac -encoding UTF-8 -d bin src/excecoes/*.java src/modelo/*.java src/controle/*.java src/visao/*.java src/Main.java` seguido de `java -cp bin Main`.)*

### 2. Executando pela raiz do repositório (`TrabalhosPraticos`)
Caso já tenha compilado os projetos na raiz com `make`, também é possível abrir a interface gráfica diretamente usando o atalho do `Makefile` mestre:

```bash
make run-bcc138-tp2
```

### 3. Comandos auxiliares (`Makefile` local)

| Comando | Descrição |
| :--- | :--- |
| `make` | Compila os arquivos `.java` de `src/` para `bin/` e gera o executável `tp_exec` |
| `make run` | Compila (se necessário) e executa `./tp_exec` |
| `make clean` | Remove a pasta `bin/` e o executável `tp_exec` |