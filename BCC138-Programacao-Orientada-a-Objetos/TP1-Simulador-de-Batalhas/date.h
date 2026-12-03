#ifndef DATE_H
#define DATE_H

#include <string>

// Representa uma data simples (dia/mês/ano)
class Date {
private:
    int dia;
    int mes;
    int ano;

public:
    Date(int dia, int mes, int ano);
    std::string formatarData() const;
};

#endif