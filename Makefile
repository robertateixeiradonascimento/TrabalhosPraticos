
# Makefile Mestre - TrabalhosPraticos UFOP

SUBDIRS = BCC138-Programacao-Orientada-a-Objetos/TP2-Loja-Virtual \
          BCC138-Programacao-Orientada-a-Objetos/TP1-Simulador-de-Batalhas \
          BCC201-Introducao-a-Programacao \
          BCC202-Estrutura-de-Dados-I/TP1-Calcular-Polinomios \
          BCC202-Estrutura-de-Dados-I/TP2-Alocacao-e-Ponteiros \
          BCC202-Estrutura-de-Dados-I/TP3-Arvore-de-Expressao-Aritmetica \
          BCC203-Estrutura-de-Dadosll/TP2-Ordenacao-Externa

MAKEFLAGS += --no-print-directory

.PHONY: all clean cleanall-bcc203 \
        run-bcc138-tp1 run-bcc138-tp2 run-bcc201 \
        run-bcc202-tp1 run-bcc202-tp2 run-bcc202-tp3 \
        run-bcc203-tp2

# Compila todos os trabalhos
all:
	@falhas=0; \
	echo "========================================"; \
	echo " COMPILANDO TODOS OS TRABALHOS"; \
	echo "========================================"; \
	for dir in $(SUBDIRS); do \
		if [ -d "$$dir" ]; then \
			echo ""; \
			echo "=== Compilando em $$dir ==="; \
			if $(MAKE) -C "$$dir"; then \
				echo "[OK] Compilacao concluida: $$dir"; \
			else \
				echo "[ERRO] Falha na compilacao: $$dir"; \
				falhas=$$((falhas + 1)); \
			fi; \
		else \
			echo "[ERRO] Diretorio nao encontrado: $$dir"; \
			falhas=$$((falhas + 1)); \
		fi; \
	done; \
	echo ""; \
	echo "========================================"; \
	if [ $$falhas -eq 0 ]; then \
		echo " TODOS OS TRABALHOS FORAM COMPILADOS"; \
	else \
		echo " QUANTIDADE DE FALHAS: $$falhas"; \
	fi; \
	echo "========================================"; \
	test $$falhas -eq 0

# Executar BCC138 - TP2
run-bcc138-tp2:
	@$(MAKE) -C BCC138-Programacao-Orientada-a-Objetos/TP2-Loja-Virtual run

# Executar BCC138 - TP1
run-bcc138-tp1:
	@$(MAKE) -C BCC138-Programacao-Orientada-a-Objetos/TP1-Simulador-de-Batalhas run

# Executar BCC201
run-bcc201:
	@$(MAKE) -C BCC201-Introducao-a-Programacao run

# Executar BCC202 - TP1
run-bcc202-tp1:
	@$(MAKE) -C BCC202-Estrutura-de-Dados-I/TP1-Calcular-Polinomios run

# Executar BCC202 - TP2
run-bcc202-tp2:
	@$(MAKE) -C BCC202-Estrutura-de-Dados-I/TP2-Alocacao-e-Ponteiros run

# Executar BCC202 - TP3
run-bcc202-tp3:
	@$(MAKE) -C BCC202-Estrutura-de-Dados-I/TP3-Arvore-de-Expressao-Aritmetica run

# Executar BCC203 - TP2
run-bcc203-tp2:
	@$(MAKE) -C BCC203-Estrutura-de-Dadosll/TP2-Ordenacao-Externa run

# Limpar todos os trabalhos
clean:
	@falhas=0; \
	for dir in $(SUBDIRS); do \
		if [ -d "$$dir" ]; then \
			echo "=== Limpando $$dir ==="; \
			if $(MAKE) -C "$$dir" clean; then \
				echo "[OK] Limpeza concluida: $$dir"; \
			else \
				echo "[ERRO] Falha ao limpar: $$dir"; \
				falhas=$$((falhas + 1)); \
			fi; \
		else \
			echo "[ERRO] Diretorio nao encontrado: $$dir"; \
			falhas=$$((falhas + 1)); \
		fi; \
	done; \
	test $$falhas -eq 0

# Limpeza especial do BCC203
cleanall-bcc203:
	@$(MAKE) -C BCC203-Estrutura-de-Dadosll/TP2-Ordenacao-Externa cleanall
