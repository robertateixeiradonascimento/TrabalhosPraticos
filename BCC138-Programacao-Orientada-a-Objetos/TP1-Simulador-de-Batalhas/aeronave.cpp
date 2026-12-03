#include "aeronave.h"
#include "aleatorio.h"

using namespace std;

Aeronave::Aeronave() : manobrabilidade(0), alcance(0) {
    sortearAtributos();
}

void Aeronave::sortearAtributos() {
    poderAtaque     = sortear(50, 90);
    manobrabilidade = sortear(30, 70);
    alcance         = sortear(20, 50);
}

int Aeronave::getPoderAtaque() const {
    return ((poderAtaque * 5) + (manobrabilidade * 3) + (alcance * 2)) / 10;
}

string Aeronave::getTipo() const {
    return "Aeronave";
}