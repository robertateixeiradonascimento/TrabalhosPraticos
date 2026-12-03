#ifndef DATE_H
#define DATE_H

#include <string>
using namespace std;

class Date {
private:
    int dia;
    int mes;
    int ano;

public:
    Date(int dia, int mes, int ano);
    string formatarData() const;
};

#endif