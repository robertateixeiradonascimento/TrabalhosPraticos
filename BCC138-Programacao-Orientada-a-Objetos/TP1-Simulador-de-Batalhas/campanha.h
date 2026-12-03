#ifndef CAMPANHA_H
#define CAMPANHA_H

#include <ostream>
#include <string>
#include <vector>
#include "batalha.h"
#include "date.h"
#include "exercito.h"

class Campanha {
private:
    std::string nomeCampanha;
    Exercito* exercitoA;
    Exercito* exercitoB;
    std::vector<Batalha*> batalhas;

public:
    Campanha(const std::string& nomeCampanha, Exercito* exercitoA,
             Exercito* exercitoB, Date dataIda, Date dataVolta);
    ~Campanha();

    // Classe dona de ponteiros: cópia proibida
    Campanha(const Campanha&) = delete;
    Campanha& operator=(const Campanha&) = delete;

    void simularBatalhas();

    // Escreve a tabela em qualquer saída (std::cout ou um arquivo)
    void gerarTabelaDePosicoes(std::ostream& saida) const;

    // Atalho que cria o arquivo e grava a tabela; retorna false se falhar
    bool salvarTabelaEmArquivo(const std::string& caminho) const;

    void mostrarUnidadeMaisDestrutiva() const;
};

#endif