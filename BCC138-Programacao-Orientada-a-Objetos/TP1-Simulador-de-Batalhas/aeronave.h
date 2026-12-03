#ifndef AERONAVE_H
#define AERONAVE_H

#include <string>
#include "unidade.h"

using namespace std;

class Aeronave : public Unidade {
private:
    int manobrabilidade;
    int alcance;

public:
    Aeronave();

    int getPoderAtaque() const override;
    string getTipo() const override;
    void sortearAtributos() override;
};

#endif