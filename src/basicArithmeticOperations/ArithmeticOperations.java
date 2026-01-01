package basicArithmeticOperations;

public class ArithmeticOperations {
    private final int firstNumber;
    private final int secondNumber;

    // Constructor
    public ArithmeticOperations(int firstNumber, int secondNumber) {
        this.firstNumber = firstNumber;
        this.secondNumber = secondNumber;
    }

    public int sum() {
        return firstNumber + secondNumber;
    }

    public int multiply() {
        return firstNumber * secondNumber;
    }

    public int subtract() {
        return firstNumber - secondNumber;
    }

    public double divide() {
        // Esse tratamento foi proposto pela IA
        if (secondNumber == 0) {
            throw new ArithmeticException("Divisão por zero não é permitida");
        }
        return (double) firstNumber / secondNumber;
    }

    public int remainder() {
        if (secondNumber == 0) {
            throw new ArithmeticException("Divisão por zero não é permitida");
        }
        return firstNumber % secondNumber;
    }
}
