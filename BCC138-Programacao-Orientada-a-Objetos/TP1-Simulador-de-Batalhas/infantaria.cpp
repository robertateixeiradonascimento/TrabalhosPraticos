#include "infantaria.h"
#include "aleatorio.h"

// Sorteia os atributos já na criação da unidade
Infantaria::Infantaria() : forca(0), velocidade(0) {
    sortearAtributos();
}

void Infantaria::sortearAtributos() {
    poderAtaque = sortear(30, 60);
    forca       = sortear(20, 50);
    velocidade  = sortear(10, 40);
}

int Infantaria::getPoderAtaque() const {
    return ((poderAtaque * 5) + (forca * 3) + (velocidade * 2)) / 10;
}

std::string Infantaria::getTipo() const {
    return "Infantaria";
}