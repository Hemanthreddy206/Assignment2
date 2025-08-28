
    public class NestedTryDemo {
        public static void main(String[] args) {
            try {
                // Outer try block
                int[] numbers = {10, 20, 30};

                try {
                    // Inner try block 1 → ArithmeticException
                    int result = numbers[0] / 0; // division by zero
                    System.out.println("Result: " + result);

                } catch (ArithmeticException e) {
                    System.out.println("Inner Catch 1: Division by zero is not allowed.");
                }

                try {
                    // Inner try block 2 → ArrayIndexOutOfBoundsException
                    System.out.println("Accessing 5th element: " + numbers[4]);

                } catch (ArrayIndexOutOfBoundsException e) {
                    System.out.println("Inner Catch 2: Array index is out of bounds.");
                }

            } catch (Exception e) {
                // Outer catch block → handles any other exceptions
                System.out.println("Outer Catch: Some other exception occurred → " + e);
            }

            System.out.println("Program continues after nested try-catch.");
        }
    }


