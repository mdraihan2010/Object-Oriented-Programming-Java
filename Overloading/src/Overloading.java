// Method Overloading Example in Java (Beginner)

class Calculator {

    // 1. Add two integers
    int add(int a, int b) {
        return a + b;
    }

    // 2. Add three integers (same method name, different parameters)
    int add(int a, int b, int c) {
        return a + b + c;
    }

    // 3. Add two double values (different parameter type)
    double add(double a, double b) {
        return a + b;
    }

    // 4. Add two strings (different parameter type)
    String add(String a, String b) {
        return a + b;
    }
}

public class Overloading {
    public static void main(String[] args) {
        Calculator ob = new Calculator();  //create object
        System.out.println("Add two integers: " + ob.add(5, 10));
        System.out.println("Add three integers: " + ob.add(5, 10, 15));
        System.out.println("Add two doubles: " + ob.add(2.5, 3.7));
        System.out.println("Add two strings: " + ob.add("Hello ", "World"));
    }
}
