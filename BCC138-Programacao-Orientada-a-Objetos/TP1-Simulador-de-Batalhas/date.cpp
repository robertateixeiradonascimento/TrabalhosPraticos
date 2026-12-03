#include "date.h"

Date::Date(int dia, int mes, int ano) : dia(dia), mes(mes), ano(ano) {}

std::string Date::formatarData() const {
    return std::to_string(dia) + "/" + std::to_string(mes) + "/" +
           std::to_string(ano);
}