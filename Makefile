# Makefile Mestre - TrabalhosPraticos UFOP

SUBDIRS = BCC138-Programacao-Orientada-a-Objetos \
          BCC201-Introducao-a-Programaacao \
          BCC202-Estrutura-de-Dados-I/TP1-Calcular-Polinomios \
          BCC202-Estrutura-de-Dados-I/TP2-Alocacao-e-Ponteiros \
          BCC202-Estrutura-de-Dados-I/TP3-Arvore-de-Expressao-Aritmetica

MAKEFLAGS += --no-print-directory

all:
	@for dir in $(SUBDIRS); do \
		if [ -d "$$dir" ]; then \
			echo "=== Compilando em $$dir ==="; \
			$(MAKE) -C $$dir; \
		fi \
	done

run-bcc138:
	@$(MAKE) -C BCC138-Programacao-Orientada-a-Objetos run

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

.PHONY: all clean run-bcc138 run-bcc201 run-bcc202-tp1 run-bcc202-tp2 run-bcc202-tp3 $(SUBDIRS)