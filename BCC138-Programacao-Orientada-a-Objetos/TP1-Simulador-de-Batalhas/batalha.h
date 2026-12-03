#ifndef BATALHA_H
#define BATALHA_H

#include <string>
#include "date.h"
#include "exercito.h"


class Batalha {
private:
    Date data;
    Exercito* exercitoA;
    Exercito* exercitoB;
    int resultadoA;   // soma dos poderes de ataque do exército A
    int resultadoB;   // soma dos poderes de ataque do exército B

    // Dá uma destruição à unidade mais forte do exército vencedor
    void registrarDestruicao(Exercito* exercito);

public:
    Batalha(Date data, Exercito* exercitoA, Exercito* exercitoB);

    void ataqueExercitoA();
    void ataqueExercitoB();
    void simularBatalha();

    std::string getResultado() const;
};

#endif