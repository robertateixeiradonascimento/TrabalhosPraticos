#ifndef BATALHA_H
#define BATALHA_H

#include <string>
#include "date.h"
#include "exercito.h"

using namespace std;


class Batalha {
private:
    Date data;
    Exercito* exercitoA;
    Exercito* exercitoB;
    int resultadoA;  
    int resultadoB;  

    void registrarDestruicao(Exercito* exercito);

public:
    Batalha(Date data, Exercito* exercitoA, Exercito* exercitoB);

    void ataqueExercitoA();
    void ataqueExercitoB();
    void simularBatalha();

    string getResultado() const;
    Date getData() const;
};

#endif