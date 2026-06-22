class Test {

    void divide(int a, int b) throws ArithmeticException {
        int result = a / b;
        System.out.println(result);
    }
}

public class Main {
    public static void main(String[] args) {

        Test t = new Test();

        try {
            t.divide(10, 0);
        }
        catch (ArithmeticException e) {
            System.out.println("Error: Division by zero");
        }
    }
}
