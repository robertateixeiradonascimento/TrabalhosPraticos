JAVAC = javac
JAVA  = java

SRC   = src
BIN   = bin
EXEC  = tp_exec
MAIN  = Main

FLAGS = -encoding UTF-8 -d $(BIN)

FONTES = $(shell find $(SRC) -name "*.java")

.PHONY: all compilar run clean

all: compilar $(EXEC)

compilar:
	@mkdir -p $(BIN)
	@$(JAVAC) $(FLAGS) $(FONTES)
	@echo "Compilacao concluida!"

$(EXEC): compilar
	@printf '#!/bin/sh\nDIR="$$(cd "$$(dirname "$$0")" && pwd)"\nexec $(JAVA) -cp "$$DIR/$(BIN)" $(MAIN) "$$@"\n' > $(EXEC)
	@chmod +x $(EXEC)

run: compilar
	@$(JAVA) -cp $(BIN) $(MAIN)

clean:
	@rm -rf $(BIN) $(EXEC)
	@echo "Arquivos compilados removidos!"