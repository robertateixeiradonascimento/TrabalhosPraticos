#ifndef UNIDADE_H
#define UNIDADE_H

#include <string>

class Unidade {
protected:
    int poderAtaque;   // atributo base, sorteado por cada subclasse
    int destruicoes;   // quantidade de destruições acumuladas

public:
    Unidade();
    virtual ~Unidade();

    // Métodos puros: tornam a classe abstrata e obrigam as filhas a implementá-los
    virtual int getPoderAtaque() const = 0;
    virtual std::string getTipo() const = 0;
    virtual void sortearAtributos() = 0;

    void somaDestruicao();
    int getDestruicoes() const;
};

#endif