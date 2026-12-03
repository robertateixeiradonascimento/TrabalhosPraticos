#include "veiculo.h"
#include "aleatorio.h"

using namespace std;

Veiculo::Veiculo() : blindagem(0), potenciaDeFogo(0) {
    sortearAtributos();
}

void Veiculo::sortearAtributos() {
    poderAtaque    = sortear(40, 80);
    blindagem      = sortear(30, 70);
    potenciaDeFogo = sortear(20, 50);
}

int Veiculo::getPoderAtaque() const {
    return ((poderAtaque * 5) + (blindagem * 4) + (potenciaDeFogo * 1)) / 10;
}

string Veiculo::getTipo() const {
    return "Veiculo";
}