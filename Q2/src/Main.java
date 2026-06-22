import java.util.Scanner;
class Task1 implements Runnable  {
public void run() {
    for (int i = 5; i > 0; i--) {
        System.out.println("Timer1: " + i);
     }
    System.out.println("Timer1 finished ");
   }
}
class Task2 implements Runnable  {
    public void run() {
        for (int i = 3; i > 0; i--) {
            System.out.println("Timer2: " + i);
        }
        System.out.println("Timer2 finished ");
    }
}
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Timer 1 ");
        int n = sc.nextInt();
        System.out.print("Timer 2 ");
        int m = sc.nextInt();
      Task1 obj1 = new Task1();
      Thread t1 = new Thread(obj1);
      Task2 obj2 = new Task2();
      Thread t2 = new Thread(obj2);
      t1.start();
      t2.start();

    }
}






