
    public class DivisionExample {
        public static void main(String[] args) {
            int a = 10;
            int b = 0; // divisor

            try {
                int result = a / b; // risky operation
                System.out.println("Result: " + result);
            } catch (ArithmeticException e) {
                System.out.println("Error: Division by zero is not allowed!");
            }

            System.out.println("Program continues after handling exception.");
        }
    }


