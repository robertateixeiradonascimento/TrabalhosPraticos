#include "date.h"

using namespace std;

Date::Date(int dia, int mes, int ano) : dia(dia), mes(mes), ano(ano) {}

string Date::formatarData() const {
    return to_string(dia) + "/" + std::to_string(mes) + "/" +
           to_string(ano);
}