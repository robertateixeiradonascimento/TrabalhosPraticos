JAVAC = javac
JAVA = java
SRC = src
BIN = bin
FLAGS = -encoding UTF-8 -d $(BIN)

FONTES = $(SRC)/excecoes/*.java $(SRC)/modelo/*.java $(SRC)/controle/*.java $(SRC)/visao/*.java $(SRC)/*.java

all: compilar

compilar:
	mkdir -p $(BIN)
	$(JAVAC) $(FLAGS) $(FONTES)

run: compilar
	$(JAVA) -cp $(BIN) Main

clean:
	rm -rf $(BIN)