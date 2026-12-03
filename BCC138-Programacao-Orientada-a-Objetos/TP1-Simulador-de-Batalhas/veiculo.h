#ifndef VEICULO_H
#define VEICULO_H

#include <string>
#include "unidade.h"

class Veiculo : public Unidade {
private:
    int blindagem;
    int potenciaDeFogo;

public:
    Veiculo();

    int getPoderAtaque() const override;
    std::string getTipo() const override;
    void sortearAtributos() override;
};

#endif