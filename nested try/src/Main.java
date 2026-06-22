public class Main {
    public static void main(String[] args) {

        try {
            // Outer try
            System.out.println("Outer try started");

            try {
                // Inner try
                int a = 10 / 0;   // ArithmeticException
            }
            catch (ArithmeticException e) {
                System.out.println("Inner catch: Division by zero");
            }

            int[] arr = new int[2];
            arr[5] = 10;   // ArrayIndexOutOfBoundsException
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Outer catch: Array index error");
        }

        System.out.println("Program finished");
    }
}
