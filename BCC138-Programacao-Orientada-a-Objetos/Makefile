JAVAC = javac
JAVA = java
SRC = src
BIN = bin
EXEC = tp_exec
FLAGS = -encoding UTF-8 -d $(BIN)

FONTES = $(SRC)/excecoes/*.java $(SRC)/modelo/*.java $(SRC)/controle/*.java $(SRC)/visao/*.java $(SRC)/*.java

.PHONY: all compilar run clean

all: compilar $(EXEC)

compilar:
	mkdir -p $(BIN)
	$(JAVAC) $(FLAGS) $(FONTES)

$(EXEC): compilar
	printf '#!/bin/sh\nexec $(JAVA) -cp $(BIN) Main "$$@"\n' > $(EXEC)
	chmod +x $(EXEC)

run: $(EXEC)
	./$(EXEC)

clean:
	rm -rf $(BIN) $(EXEC)