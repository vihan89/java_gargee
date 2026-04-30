class Calculator {
    int a, b;

    Calculator(int a, int b) {
        this.a = a;
        this.b = b;
    }

    int add() { return a + b; }
    int subtract() { return a - b; }
    int multiply() { return a * b; }
    double divide() { return b == 0 ? 0 : (double) a / b; }

    long factorial(int n) {
        long f = 1;
        for (int i = 2; i <= n; i++) f *= i;
        return f;
    }
}

public class Main {
    public static void main(String[] args) {
        Calculator c = new Calculator(10, 3);
        int choice = 1; // 1 add, 2 subtract, 3 multiply, 4 divide, 5 factorial

        switch (choice) {
            case 1: System.out.println("Add: " + c.add()); break;
            case 2: System.out.println("Subtract: " + c.subtract()); break;
            case 3: System.out.println("Multiply: " + c.multiply()); break;
            case 4: System.out.println("Divide: " + c.divide()); break;
            case 5: System.out.println("Factorial: " + c.factorial(5)); break;
            default: System.out.println("Invalid choice");
        }
    }
}
