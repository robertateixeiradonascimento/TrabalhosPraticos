
# Makefile Mestre - TrabalhosPraticos UFOP

SUBDIRS = \
	BCC138-Programacao-Orientada-a-Objetos \
	BCC201-Introducao-a-Programacao \
	BCC202-Estrutura-de-Dados-I/TP1-Calcular-Polinomios \
	BCC202-Estrutura-de-Dados-I/TP2-Alocacao-e-Ponteiros \
	BCC202-Estrutura-de-Dados-I/TP3-Arvore-de-Expressao-Aritmetica \
	BCC203-Estrutura-de-Dadosll/TP2-Ordenacao-Externa

# Compila todos os projetos
all:
	@echo "Compilando todos os projetos..."
	@for dir in $(SUBDIRS); do \
		if [ -d "$$dir" ]; then \
			echo "Compilando: $$dir"; \
			$(MAKE) -s -C "$$dir" || exit 1; \
		else \
			echo "Pasta nao encontrada: $$dir"; \
			exit 1; \
		fi; \
	done
	@echo "Todos os projetos foram compilados!"

# Executar BCC138
run-bcc138:
	@$(MAKE) -s -C BCC138-Programacao-Orientada-a-Objetos run

# Executar BCC201
run-bcc201:
	@$(MAKE) -s -C BCC201-Introducao-a-Programacao run

# Executar BCC202 - TP1
run-bcc202-tp1:
	@$(MAKE) -s -C BCC202-Estrutura-de-Dados-I/TP1-Calcular-Polinomios run

# Executar BCC202 - TP2
run-bcc202-tp2:
	@$(MAKE) -s -C BCC202-Estrutura-de-Dados-I/TP2-Alocacao-e-Ponteiros run

# Executar BCC202 - TP3
run-bcc202-tp3:
	@$(MAKE) -s -C BCC202-Estrutura-de-Dados-I/TP3-Arvore-de-Expressao-Aritmetica run

# Executar BCC203 - TP2
run-bcc203-tp2:
	@$(MAKE) -s -C BCC203-Estrutura-de-Dadosll/TP2-Ordenacao-Externa run

# Limpar todos os projetos
clean:
	@echo "Limpando todos os projetos..."
	@for dir in $(SUBDIRS); do \
		if [ -d "$$dir" ]; then \
			echo "Limpando: $$dir"; \
			$(MAKE) -s -C "$$dir" clean; \
		fi; \
	done
	@echo "Limpeza concluida!"

.PHONY: all clean run-bcc138 run-bcc201 \
	run-bcc202-tp1 run-bcc202-tp2 run-bcc202-tp3 \
	run-bcc203-tp2
