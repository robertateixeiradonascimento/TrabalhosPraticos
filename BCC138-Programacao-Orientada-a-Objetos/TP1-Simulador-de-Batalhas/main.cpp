#include <iostream>
#include "aeronave.h"
#include "campanha.h"
#include "date.h"
#include "exercito.h"
#include "infantaria.h"
#include "veiculo.h"

// Monta um exército com a composição pedida no enunciado:
// 2 unidades de infantaria, 2 veículos e 1 aeronave
void montarExercito(Exercito& exercito) {
    exercito.adicionarUnidade(new Infantaria());
    exercito.adicionarUnidade(new Infantaria());
    exercito.adicionarUnidade(new Veiculo());
    exercito.adicionarUnidade(new Veiculo());
    exercito.adicionarUnidade(new Aeronave());
}

int main() {
    // Os exércitos ficam na pilha: são liberados automaticamente ao fim do main
    // (e as unidades são deletadas pelo destrutor de Exercito)
    Exercito exercitoA("Exército Vermelho");
    Exercito exercitoB("Exército Azul");
    montarExercito(exercitoA);
    montarExercito(exercitoB);

    Campanha campanha("Guerra das Fronteiras", &exercitoA, &exercitoB,
                      Date(15, 10, 2026), Date(22, 10, 2026));

    campanha.simularBatalhas();
    std::cout << "\n=== Exércitos depois da campanha ===\n";
    exercitoA.imprimeUnidades();
    exercitoB.imprimeUnidades();

    std::cout << "\n========================================";
    campanha.gerarTabelaDePosicoes(std::cout);

    // A mesma tabela também pode ser salva em arquivo
    if (campanha.salvarTabelaEmArquivo("tabela.txt")) {
        std::cout << "\nTabela salva em tabela.txt\n";
    } else {
        std::cout << "\nNão foi possível salvar tabela.txt\n";
    }

    campanha.mostrarUnidadeMaisDestrutiva();
    std::cout << "========================================\n";

    return 0;
}