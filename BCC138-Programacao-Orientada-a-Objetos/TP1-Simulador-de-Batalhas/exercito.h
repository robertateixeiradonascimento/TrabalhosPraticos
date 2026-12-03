#ifndef EXERCITO_H
#define EXERCITO_H

#include <string>
#include <vector>
#include "unidade.h"

class Exercito {
private:
    std::string nome;
    std::vector<Unidade*> unidades;
    int vitorias;
    int derrotas;
    int empates;

public:
    explicit Exercito(const std::string& nome);
    ~Exercito();

    // Como a classe é dona de ponteiros, a cópia é proibida
    // (evitaria dois exércitos dando delete nas mesmas unidades)
    Exercito(const Exercito&) = delete;
    Exercito& operator=(const Exercito&) = delete;

    void adicionarUnidade(Unidade* unidade);
    void imprimeUnidades() const;

    void somaVitoria();
    void somaDerrota();
    void somaEmpate();

    std::string getNome() const;
    std::string getResultados() const;
    int getPontos() const;   // 3 por vitória, 1 por empate
    const std::vector<Unidade*>& getUnidades() const;
};

#endif