#include "aleatorio.h"
#include <random>

using namespace std;

int sortear(int min, int max) {
    //o gerador é criado uma única vez e semeado por um dispositivo aleatório
    static mt19937 gerador{random_device{}()};
    uniform_int_distribution<int> distribuicao(min, max);
    return distribuicao(gerador);
}