#ifndef VEICULO_H
#define VEICULO_H

#include <string>
#include "unidade.h"

using namespace std;

class Veiculo : public Unidade {
private:
    int blindagem;
    int potenciaDeFogo;

public:
    Veiculo();

    int getPoderAtaque() const override;
    string getTipo() const override;
    void sortearAtributos() override;
};

#endif