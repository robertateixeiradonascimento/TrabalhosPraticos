#include "batalha.h"
#include <algorithm>
#include <vector>

using namespace std;

//lista de inicialização: constrói o Date diretamente com o valor recebido
Batalha::Batalha(Date data, Exercito* exercitoA, Exercito* exercitoB)
    : data(data), exercitoA(exercitoA), exercitoB(exercitoB),
      resultadoA(0), resultadoB(0) {}

//sorteia de novo os atributos de cada unidade do exército A
//e soma os poderes de ataque para obter o resultado do ataque
void Batalha::ataqueExercitoA() {
    resultadoA = 0;
    if (exercitoA == nullptr) {
        return;
    }

    const vector<Unidade*>& unidades = exercitoA->getUnidades();

    for (Unidade* unidade : unidades) {
        unidade->sortearAtributos();
        resultadoA += unidade->getPoderAtaque();
    }
}

//mesmo procedimento para o exército B
void Batalha::ataqueExercitoB() {
    resultadoB = 0;
    if (exercitoB == nullptr) {
        return;
    }

    const vector<Unidade*>& unidades = exercitoB->getUnidades();

    for (Unidade* unidade : unidades) {
        unidade->sortearAtributos();
        resultadoB += unidade->getPoderAtaque();
    }
}

//executa os dois ataques e atualiza o histórico dos exércitos.
//vence quem tiver a maior soma de poderes de ataque.
void Batalha::simularBatalha() {
    if (exercitoA == nullptr || exercitoB == nullptr) {
        return;
    }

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

// Formato exato do enunciado: Nome do Exército A 0 x 0 Nome do Exército B
string Batalha::getResultado() const {
    if (exercitoA == nullptr || exercitoB == nullptr) {
        return "";
    }

    return exercitoA->getNome() + " " + to_string(resultadoA) +
           " x " + to_string(resultadoB) + " " + exercitoB->getNome();
}

Date Batalha::getData() const {
    return data;
}

//regra de destruição adotada: a unidade de maior poder de ataque
//do exército vencedor é quem ganha a destruição da batalha.
void Batalha::registrarDestruicao(Exercito* exercito) {
    if (exercito == nullptr) {
        return;
    }

    const vector<Unidade*>& unidades = exercito->getUnidades();
    if (unidades.empty()) {
        return;
    }

    auto maisForte = max_element(
        unidades.begin(), unidades.end(),
        [](const Unidade* a, const Unidade* b) {
            return a->getPoderAtaque() < b->getPoderAtaque();
        });

    (*maisForte)->somaDestruicao();
}