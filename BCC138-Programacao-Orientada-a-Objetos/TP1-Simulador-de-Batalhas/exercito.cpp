#include "exercito.h"
#include <iostream>

using namespace std;

Exercito::Exercito(const string& nome)
    : nome(nome), vitorias(0), derrotas(0), empates(0) {}


Exercito::~Exercito() {
    for (Unidade* unidade : unidades) {
        delete unidade;
    }
    unidades.clear();
}

void Exercito::adicionarUnidade(Unidade* unidade) {
    unidades.push_back(unidade);
}

void Exercito::imprimeUnidades() const {
    std::cout << "Exército: " << nome << std::endl;

    for (size_t i = 0; i < unidades.size(); i++) {
        std::cout << "  Unidade " << i + 1
                  << " (" << unidades[i]->getTipo() << ")"
                  << " - Poder de ataque: " << unidades[i]->getPoderAtaque()
                  << " - Destruições: " << unidades[i]->getDestruicoes()
                  << std::endl;
    }
}

void Exercito::somaVitoria() { 
    vitorias++;
}
void Exercito::somaDerrota() { 
    derrotas++; 
}
void Exercito::somaEmpate()  {
     empates++;
}

string Exercito::getNome() const {
    return nome;
}

//formato pedido no enunciado: Vitórias: 0, Empates: 0, Derrotas: 0.
string Exercito::getResultados() const {
    return "Vitórias: " + std::to_string(vitorias) +
           ", Empates: " + std::to_string(empates) +
           ", Derrotas: " + std::to_string(derrotas) + ".";
}

int Exercito::getPontos() const {
    return vitorias * 3 + empates;
}

//retorna por referência constante para não copiar o vetor a cada chamada
const vector<Unidade*>& Exercito::getUnidades() const {
    return unidades;
}