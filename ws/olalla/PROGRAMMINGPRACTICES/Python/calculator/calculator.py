
from operations import Operations

def main():

    operations = Operations()
    bandera = True

    operation_methods = {
        1: operations.add,
        2: operations.subtract,
        3: operations.multiply,
        4: operations.divide
    }

    print("=====Calculadora=====")

    while bandera:

        print("Seleccione la operación que desea realizar:")
        print("1. Suma")
        print("2. Resta")
        print("3. Multiplicación")
        print("4. División")
        print("5. Salir")

        try:
            op = int(input("Ingrese el número de la operación (1-5): "))
        except ValueError:
            print("Por favor, ingrese un número válido.")
            continue

        if op in (1, 2, 3, 4):

            try:
                num1 = float(input("Ingrese el primer número: "))
                num2 = float(input("Ingrese el segundo número: "))

                result = operation_methods[op](num1, num2)
                print("El resultado es:", result)

            except ValueError:
                print("Por favor, ingrese números válidos.")

            except ZeroDivisionError as error:
                print(error)

        elif op == 5:
            bandera = False
            print("Saliendo de la calculadora...")

        else:
            print("Opción inválida")

        if bandera:
            respuesta = input("¿Desea realizar otra operación? (s/n): ")

            if respuesta.lower() == "n":
                bandera = False
                print("Saliendo de la calculadora...")


if __name__ == "__main__":
    main()
