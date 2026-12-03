#ifndef UNIDADE_H
#define UNIDADE_H

#include <string>

using namespace std;

class Unidade {
protected:
    int poderAtaque;   
    int destruicoes;   
public:
    Unidade();
    virtual ~Unidade();

    //métodos puros: implemenatdos nas classes filhas
    virtual int getPoderAtaque() const = 0;
    virtual string getTipo() const = 0;
    virtual void sortearAtributos() = 0;

    void somaDestruicao();
    int getDestruicoes() const;
};

#endif