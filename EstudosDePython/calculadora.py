operacoesValidas = ["+", "-", "*", "/"]

while True:
    operador = input("Operação ou Enter para sair: ")
    if operador == "":
        break
    if operador not in operacoesValidas:
        print("Operação inválida")
        continue

    try:
        a = float(input("Primeiro número: "))
        b = float(input("Segundo número: "))
    except ValueError: 
        print("Valores inválidos! Digite um número")
        continue

    if operador == "+":
        print(a + b)
    elif operador == "-":
        print(a - b)
    elif operador == "*":
        print(a * b)
    elif operador == "/":
        if b != 0:
            print(a / b)
        else:
            print("ERRO: divisão por zero")
    

