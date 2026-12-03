#include "aleatorio.h"
#include <random>

int sortear(int min, int max) {
    // O gerador é criado uma única vez e semeado por um dispositivo aleatório
    static std::mt19937 gerador{std::random_device{}()};
    std::uniform_int_distribution<int> distribuicao(min, max);
    return distribuicao(gerador);
}