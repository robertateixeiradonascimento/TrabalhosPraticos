#ifndef REGISTRO_H
#define REGISTRO_H

typedef struct {
    long  inscricao;
    float nota;
    char  estado[3];
    char  cidade[51];
    char  curso[31];
    union {
        int congelado;
        int marcado;
    };
} Registro;

typedef Registro TipoRegistro; 

#endif
