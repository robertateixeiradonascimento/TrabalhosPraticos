#ifndef INFANTARIA_H
#define INFANTARIA_H

#include <string>
#include "unidade.h"

using namespace std;

class Infantaria : public Unidade {
private:
    int forca;
    int velocidade;

public:
    Infantaria();

    int getPoderAtaque() const override;
    string getTipo() const override;
    void sortearAtributos() override;
};

#endif