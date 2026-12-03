#include "campanha.h"
#include <algorithm>
#include <fstream>
#include <iostream>

// Cria a batalha de ida (A x B) e a de volta (B x A)
Campanha::Campanha(const std::string& nomeCampanha, Exercito* exercitoA,
                   Exercito* exercitoB, Date dataIda, Date dataVolta)
    : nomeCampanha(nomeCampanha), exercitoA(exercitoA), exercitoB(exercitoB) {
    batalhas.push_back(new Batalha(dataIda, exercitoA, exercitoB));
    batalhas.push_back(new Batalha(dataVolta, exercitoB, exercitoA));
}

// Libera apenas as batalhas, pois os exércitos pertencem a outra parte do programa
Campanha::~Campanha() {
    for (Batalha* batalha : batalhas) {
        delete batalha;
    }
    batalhas.clear();
}

// Simula as batalhas na ordem em que foram criadas (ida, depois volta)
void Campanha::simularBatalhas() {
    for (Batalha* batalha : batalhas) {
        batalha->simularBatalha();
    }
}

// Mostra o resultado de cada batalha e a classificação final,
// ordenada por pontos (vitória = 3, empate = 1, derrota = 0)
void Campanha::gerarTabelaDePosicoes(std::ostream& saida) const {
    std::vector<const Exercito*> ranking = {exercitoA, exercitoB};

    std::stable_sort(ranking.begin(), ranking.end(),
        [](const Exercito* a, const Exercito* b) {
            return a->getPontos() > b->getPontos();
        });

    saida << "\nTabela de posições - " << nomeCampanha << "\n";

    saida << "\nBatalhas:\n";
    for (const Batalha* batalha : batalhas) {
        saida << "  " << batalha->getResultado() << "\n";
    }

    saida << "\nClassificação:\n";
    for (size_t i = 0; i < ranking.size(); i++) {
        saida << "  " << i + 1 << "º " << ranking[i]->getNome()
              << " (" << ranking[i]->getPontos() << " pts) - "
              << ranking[i]->getResultados() << "\n";
    }
}

// Reaproveita gerarTabelaDePosicoes, só trocando a saída para um arquivo
bool Campanha::salvarTabelaEmArquivo(const std::string& caminho) const {
    std::ofstream arquivo(caminho);
    if (!arquivo.is_open()) {
        return false;
    }
    gerarTabelaDePosicoes(arquivo);
    return true;
}

// Percorre as unidades dos dois exércitos e mostra a que acumulou
// mais destruições, indicando o tipo e o exército a que pertence
void Campanha::mostrarUnidadeMaisDestrutiva() const {
    const Unidade* melhor = nullptr;
    const Exercito* dono = nullptr;

    for (const Exercito* exercito : {exercitoA, exercitoB}) {
        for (const Unidade* unidade : exercito->getUnidades()) {
            if (melhor == nullptr ||
                unidade->getDestruicoes() > melhor->getDestruicoes()) {
                melhor = unidade;
                dono = exercito;
            }
        }
    }

    if (melhor == nullptr) {
        std::cout << "Nenhuma unidade na campanha.\n";
        return;
    }

    std::cout << "\nUnidade mais destrutiva da campanha " << nomeCampanha
              << ": " << melhor->getTipo() << " do " << dono->getNome()
              << " com " << melhor->getDestruicoes()
              << " destruição(ões)\n";
}