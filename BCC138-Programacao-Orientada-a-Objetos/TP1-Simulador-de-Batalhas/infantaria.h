#ifndef INFANTARIA_H
#define INFANTARIA_H

#include <string>
#include "unidade.h"

class Infantaria : public Unidade {
private:
    int forca;
    int velocidade;

public:
    Infantaria();

    int getPoderAtaque() const override;
    std::string getTipo() const override;
    void sortearAtributos() override;
};

#endif