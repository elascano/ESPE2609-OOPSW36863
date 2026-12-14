class Operations:

    def add(self, number1, number2):
        sum = number1 + number2
        return sum

    def subtract(self, number1, number2):
        subtraction = number1 - number2
        return subtraction

    def multiply(self, number1, number2):
        product = number1 * number2
        return product

    def divide(self, number1, number2):
        if number2 == 0:
            raise ZeroDivisionError("Error: No se puede dividir entre cero.")
        division = number1 / number2
        return division
