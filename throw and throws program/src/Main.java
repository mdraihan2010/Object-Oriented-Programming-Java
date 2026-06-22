class Test {
    // method declares exception using throws
    void checkAge(int age) throws ArithmeticException {
        // manually throwing exception using throw
        if (age < 18) {
            throw new ArithmeticException("Not eligible to vote");
        }
        else {
            System.out.println("Eligible to vote");
        }
    }
}

public class Main {
    public static void main(String[] args) {

        Test t = new Test();

        try {
            t.checkAge(16);   // change value to test
        }
        catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("Program continues normally");
    }
}
