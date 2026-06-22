public class Main {
    public static void main(String[] args) {

        try {
            // Main risky code
            int a = 10 / 0;   // ArithmeticException
        }
        catch (ArithmeticException e) {
            System.out.println("Outer catch: Division by zero");
        }
        finally {
            System.out.println("Outer finally started");

            // try-catch-finally inside finally
            try {
                String s = null;
                System.out.println(s.length());  // NullPointerException
            }
            catch (NullPointerException ex) {
                System.out.println("Inner catch: Null pointer error");
            }
            finally {
                System.out.println("Inner finally always runs");
            }

            System.out.println("Outer finally ended");
        }

        System.out.println("Program finished safely");
    }
}
