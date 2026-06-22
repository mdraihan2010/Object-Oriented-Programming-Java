import java.util.Scanner;
public class Test {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        try {
            System.out.print("Please enter a number : ");
            int a = input.nextInt();
            System.out.print("Please enter another number : ");
            int b = input.nextInt();
            System.out.println("Result : "+a / b);
        }
        catch (ArithmeticException e) {
            System.out.println("Error: Division by zero");
        }
        finally {
            System.out.println("This block always runs");
        }
    }
}
