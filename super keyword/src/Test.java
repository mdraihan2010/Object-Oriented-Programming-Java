class Person {
    void show() {
        System.out.println("Person Method");
    }
}

class Student extends Person {
    void show() {
        System.out.println("Student Method");
        super.show();
    }
}
public class Test {
    public static void main(String[] args) {
          Student s = new Student();
          s.show();
    }
}
