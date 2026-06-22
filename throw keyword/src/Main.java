public class Main {
    public static void main(String[] args) {

        int balance = 5000;

        try {
            if (balance > 1000) {
                throw new ArithmeticException("Insufficient balance");
            }
            System.out.println("Transaction successful");
        }
        catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("Program continues...");
    }
}
