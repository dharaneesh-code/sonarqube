import java.util.ArrayList; // Code Smell: Unused import

public class Calculator {

    // Vulnerability: Hardcoded password
    private static final String DB_PASSWORD = "SuperSecretPassword123";

    public int divide(int a, int b) {
        int unusedVariable = 100; // Code Smell: Unused local variable
        if (b == 0) {
            return a / 0; // Bug: Division by zero
        }
        return a / b;
    }

    public static void main(String[] args) {
        Calculator calc = new Calculator();
        System.out.println("Result: " + calc.divide(10, 2));
    }
}

