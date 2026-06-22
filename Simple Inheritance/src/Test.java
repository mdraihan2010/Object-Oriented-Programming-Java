class student{
    int roll,marks;
    String name;
    void input(){
        System.out.println("Enter your roll & marks");
    }
}
class Raihan extends student{
    void display(){
        roll = 1;
        name="Raihan";
        marks = 89;
        System.out.println(roll+" "+name+" "+marks);
    }
}
public class Test {
   public static void main(String[] args) {
        Raihan r = new Raihan();
        r.input();
        r.display();
    }
}
