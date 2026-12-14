
import espe.edu.ec.calculator.control.Operations;
import java.util.Scanner;


/**
 *
 * @author Julian Olalla, 404 Founders, @ESPE
 */
public class CalculatorApp {    

    public static void main(String[] args) {
        Operations operations = new Operations();
        Scanner scanner = new Scanner(System.in);
        float num1;
        float num2;
        float result;
        int op;
        boolean bandera = true;

        System.out.println("=====CALCULADORA=====");
        while (bandera) {
            System.out.println("""                          
                           1.Sumar
                           2.Restar
                           3.Multiplicar
                           4.Dividir
                           5.Salir
                           Seleccione una opcion: """);
            op = scanner.nextInt();
            switch (op) {
                case 1 -> {
                    System.out.println("Ingrese numero 1: ");
                    num1 = scanner.nextFloat();
                    System.out.println("Ingrese numero 2: ");
                    num2 = scanner.nextFloat();

                    result = operations.add(num1, num2);
                    System.out.println("La suma es :" + result + "\n");
                    break;
                }
                case 2 -> {
                    System.out.println("Ingrese numero 1: ");
                    num1 = scanner.nextFloat();
                    System.out.println("Ingrese numero 2: ");
                    num2 = scanner.nextFloat();

                    result = operations.subtract(num1, num2);
                    System.out.println("La resta es :" + result + "\n");
                    break;
                }
                case 3 -> {
                    System.out.println("Ingrese numero 1: ");
                    num1 = scanner.nextFloat();
                    System.out.println("Ingrese numero 2: ");
                    num2 = scanner.nextFloat();

                    result = operations.multiply(num1, num2);
                    System.out.println("La multiplicaion es :" + result + "\n");
                }
                case 4 -> {
                    System.out.println("Ingrese numero 1: ");
                    num1 = scanner.nextFloat();
                    System.out.println("Ingrese numero 2: ");
                    num2 = scanner.nextFloat();

                    result = operations.divide(num1, num2);
                    System.out.println("La division es :" + result + "\n");
                    break;
                }
                case 5 -> {
                    bandera = false;
                    break;
                }
                default -> {
                    System.out.println("Opción inválida");
                }
            }

            scanner.nextLine();

            System.out.println("Desea hacer otro cálculo (s/n)");
            String answer = scanner.nextLine();

            if (answer.equalsIgnoreCase("n")) {
                bandera = false;
            }
        }
    }
}


