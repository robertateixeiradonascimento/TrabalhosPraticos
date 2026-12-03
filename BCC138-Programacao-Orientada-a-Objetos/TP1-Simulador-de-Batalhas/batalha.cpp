#include "batalha.h"
#include <algorithm>
#include <vector>

// Lista de inicialização: constrói o Date diretamente com o valor recebido
Batalha::Batalha(Date data, Exercito* exercitoA, Exercito* exercitoB)
    : data(data), exercitoA(exercitoA), exercitoB(exercitoB),
      resultadoA(0), resultadoB(0) {}

// Sorteia de novo os atributos de cada unidade do exército A
// e soma os poderes de ataque para obter o resultado do ataque
void Batalha::ataqueExercitoA() {
    resultadoA = 0;
    const std::vector<Unidade*>& unidades = exercitoA->getUnidades();

    for (Unidade* unidade : unidades) {
        unidade->sortearAtributos();
        resultadoA += unidade->getPoderAtaque();
    }
}

// Mesmo procedimento para o exército B
void Batalha::ataqueExercitoB() {
    resultadoB = 0;
    const std::vector<Unidade*>& unidades = exercitoB->getUnidades();

    for (Unidade* unidade : unidades) {
        unidade->sortearAtributos();
        resultadoB += unidade->getPoderAtaque();
    }
}

// Executa os dois ataques e atualiza o histórico dos exércitos.
// Vence quem tiver a maior soma de poderes de ataque.
void Batalha::simularBatalha() {
    ataqueExercitoA();
    ataqueExercitoB();

    if (resultadoA > resultadoB) {
        exercitoA->somaVitoria();
        exercitoB->somaDerrota();
        registrarDestruicao(exercitoA);
    } else if (resultadoB > resultadoA) {
        exercitoB->somaVitoria();
        exercitoA->somaDerrota();
        registrarDestruicao(exercitoB);
    } else {
        exercitoA->somaEmpate();
        exercitoB->somaEmpate();
    }
}

// Formato: [data] Nome A 0 x 0 Nome B
std::string Batalha::getResultado() const {
    return "[" + data.formatarData() + "] " + exercitoA->getNome() + " " +
           std::to_string(resultadoA) + " x " + std::to_string(resultadoB) +
           " " + exercitoB->getNome();
}

// Regra de destruição adotada: a unidade de maior poder de ataque
// do exército vencedor é quem ganha a destruição da batalha.
void Batalha::registrarDestruicao(Exercito* exercito) {
    const std::vector<Unidade*>& unidades = exercito->getUnidades();
    if (unidades.empty()) {
        return;
    }

    auto maisForte = std::max_element(
        unidades.begin(), unidades.end(),
        [](const Unidade* a, const Unidade* b) {
            return a->getPoderAtaque() < b->getPoderAtaque();
        });

    (*maisForte)->somaDestruicao();
}