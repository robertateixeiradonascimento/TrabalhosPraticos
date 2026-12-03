#include "unidade.h"

using namespace std;

Unidade::Unidade() : poderAtaque(0), destruicoes(0) {}

Unidade::~Unidade() {}

void Unidade::somaDestruicao() {
    destruicoes++;
}

int Unidade::getDestruicoes() const {
    return destruicoes;
}