CXX      = g++
CXXFLAGS = -Wall -Wextra -Wpedantic -std=c++17
OBJ      = main.o unidade.o infantaria.o veiculo.o aeronave.o \
           exercito.o batalha.o campanha.o date.o aleatorio.o
HEADERS  = $(wildcard *.h)

all: programa

programa: $(OBJ)
	$(CXX) $(CXXFLAGS) $(OBJ) -o programa

%.o: %.cpp $(HEADERS)
	$(CXX) $(CXXFLAGS) -c $< -o $@

run: programa
	./programa

clean:
	rm -f $(OBJ) programa tabela.txt

.PHONY: all run clean