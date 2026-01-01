package basicArithmeticOperations;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner inputNumber = new Scanner(System.in);
        System.out.print("Digite o primeiro número: ");
        int numberOne = inputNumber.nextInt();

        System.out.print("Digite o segundo número: ");
        int numberTwo = inputNumber.nextInt();

        ArithmeticOperations operation = new ArithmeticOperations(numberOne, numberTwo);
        int operationResult;


        while (true) {
            System.out.println("""
                    Operações:
                    1 - Soma
                    2 - Subtração
                    3 - Multiplicação
                    4 - Divisão
                    5 - Resto da divisão
                    6 - Sair
                    """);

            System.out.print("Digite a sua escolha: ");
            int chosenNumber = inputNumber.nextInt();

            switch (chosenNumber) {
                case 1:
                    operationResult = operation.sum();
                    System.out.println("\n#########################################################");
                    System.out.println("Resultado:\n" + numberOne + " + " + numberTwo + " = " + operationResult);
                    System.out.println("#########################################################\n");
                    break;
                case 2:
                    operationResult = operation.subtract();
                    System.out.println("\n#########################################################");
                    System.out.println("Resultado:\n" + numberOne + " - " + numberTwo + " = " + operationResult);
                    System.out.println("#########################################################\n");
                    break;
                case 3:
                    operationResult = operation.multiply();
                    System.out.println("\n#########################################################");
                    System.out.println("Resultado:\n" + numberOne + " x " + numberTwo + " = " + operationResult);
                    System.out.println("#########################################################\n");
                    break;
                case 4:
                    double divisionResult = operation.divide();
                    // Melhoria proposta pela IA - condicional para mostrar int ou double
                    if (divisionResult == (int) divisionResult) {
                        System.out.println("\n#########################################################");
                        System.out.printf("%d ÷ %d = %d%n", numberOne, numberTwo, (int) divisionResult);
                        System.out.println("#########################################################\n");
                        break;
                    } else {
                        System.out.println("\n#########################################################");
                        System.out.printf("%d ÷ %d = %.2f%n", numberOne, numberTwo, divisionResult);
                        System.out.println("#########################################################\n");
                        break;
                    }
                case 5:
                    operationResult = operation.remainder();
                    System.out.println("\n#########################################################");
                    System.out.println("Resultado:\n" + numberOne + " mod " + numberTwo + " = " + operationResult);
                    System.out.println("#########################################################\n");
                    break;
                case 6:
                    System.out.println("\nPrograma finalizado!!!");
                    return;
                default:
                    System.out.println("\nOpção inválida.\n");
            }
        }
    }
}
