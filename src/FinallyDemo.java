
    public class FinallyDemo {
        public static void main(String[] args) {
            // Case 1: Exception occurs
            try {
                int a = 10;
                int b = 0;
                int result = a / b;  // risky: division by zero
                System.out.println("Result: " + result);
            } catch (ArithmeticException e) {
                System.out.println("Caught Exception: Division by zero is not allowed.");
            } finally {
                System.out.println("Finally Block (Case 1): Always executed.");
            }

            System.out.println("-----------------------------------");

            // Case 2: No exception occurs
            try {
                int x = 10;
                int y = 2;
                int result = x / y;  // safe division
                System.out.println("Result: " + result);
            } catch (ArithmeticException e) {
                System.out.println("Caught Exception: " + e);
            } finally {
                System.out.println("Finally Block (Case 2): Always executed.");
            }

            System.out.println("Program continues after try-catch-finally.");
        }
    }


