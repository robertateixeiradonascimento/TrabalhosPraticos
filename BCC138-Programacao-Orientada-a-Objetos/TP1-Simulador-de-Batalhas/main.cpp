#include <iostream>
#include "aeronave.h"
#include "campanha.h"
#include "date.h"
#include "exercito.h"
#include "infantaria.h"
#include "veiculo.h"

using namespace std;

// 2 unidades de infantaria, 2 veículos e 1 aeronave
void montarExercito(Exercito& exercito) {
    exercito.adicionarUnidade(new Infantaria());
    exercito.adicionarUnidade(new Infantaria());
    exercito.adicionarUnidade(new Veiculo());
    exercito.adicionarUnidade(new Veiculo());
    exercito.adicionarUnidade(new Aeronave());
}

int main() {
    Exercito exercitoA("Exército Vermelho");
    Exercito exercitoB("Exército Azul");
    montarExercito(exercitoA);
    montarExercito(exercitoB);

    Campanha campanha("Guerra das Fronteiras", &exercitoA, &exercitoB, Date(15, 10, 2026), Date(22, 10, 2026));

    campanha.simularBatalhas();
    cout << "\n=== Exércitos depois da campanha ===\n";
    exercitoA.imprimeUnidades();
    exercitoB.imprimeUnidades();

    cout << "\n========================================";
    campanha.gerarTabelaDePosicoes(cout);

    if (campanha.salvarTabelaEmArquivo("tabela.txt")) {
        cout << "\nTabela salva em tabela.txt\n";
    } else {
        cout << "\nNão foi possível salvar tabela.txt\n";
    }

    campanha.mostrarUnidadeMaisDestrutiva();
    cout << "========================================\n";

    return 0;
}