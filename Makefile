
# Makefile Mestre - TrabalhosPraticos UFOP

SUBDIRS = BCC138-Programacao-Orientada-a-Objetos/TP2-Loja-Virtual \
          BCC138-Programacao-Orientada-a-Objetos/TP1-Simulador-de-Batalhas \
          BCC201-Introducao-a-Programacao \
          BCC202-Estrutura-de-Dados-I/TP1-Calcular-Polinomios \
          BCC202-Estrutura-de-Dados-I/TP2-Alocacao-e-Ponteiros \
          BCC202-Estrutura-de-Dados-I/TP3-Arvore-de-Expressao-Aritmetica \
          BCC203-Estrutura-de-Dadosll/TP2-Ordenacao-Externa

MAKEFLAGS += --no-print-directory

.PHONY: all clean cleanall-bcc203 run-bcc138-tp1 run-bcc138-tp2 run-bcc201 \
        run-bcc202-tp1 run-bcc202-tp2 run-bcc202-tp3

all:
	@for dir in $(SUBDIRS); do \
		if [ -d "$$dir" ]; then \
			echo "=== Compilando em $$dir ==="; \
			$(MAKE) -C $$dir; \
		fi \
	done

run-bcc138-tp2:
	@$(MAKE) -C BCC138-Programacao-Orientada-a-Objetos/TP2-Loja-Virtual run

run-bcc138-tp1:
	@$(MAKE) -C BCC138-Programacao-Orientada-a-Objetos/TP1-Simulador-de-Batalhas run

run-bcc201:
	@$(MAKE) -C BCC201-Introducao-a-Programacao run

run-bcc202-tp1:
	@$(MAKE) -C BCC202-Estrutura-de-Dados-I/TP1-Calcular-Polinomios run

run-bcc202-tp2:
	@$(MAKE) -C BCC202-Estrutura-de-Dados-I/TP2-Alocacao-e-Ponteiros run

run-bcc202-tp3:
	@$(MAKE) -C BCC202-Estrutura-de-Dados-I/TP3-Arvore-de-Expressao-Aritmetica run

clean:
	@for dir in $(SUBDIRS); do \
		if [ -d "$$dir" ]; then \
			echo "=== Limpando $$dir ==="; \
			$(MAKE) -C $$dir clean; \
		fi \
	done

cleanall-bcc203:
	@$(MAKE) -C BCC203-Estrutura-de-Dadosll/TP2-Ordenacao-Externa cleanall
