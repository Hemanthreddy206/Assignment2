
    public class MultipleCatchDemo {
        public static void main(String[] args) {
            try {
                // Example 1: Arithmetic Exception
                int a = 10;
                int b = 0;
                int result = a / b; // risky (division by zero)

                // Example 2: Null Pointer Exception
                String str = null;
                System.out.println(str.length());

            } catch (ArithmeticException e) {
                System.out.println("Caught ArithmeticException: Cannot divide by zero.");
            } catch (NullPointerException e) {
                System.out.println("Caught NullPointerException: Null value accessed.");
            } catch (Exception e) {
                System.out.println("Caught General Exception: " + e);
            }

            System.out.println("Program continues after exception handling.");
        }
    }


