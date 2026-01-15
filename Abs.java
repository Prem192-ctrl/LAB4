//public class Abs {
    import java.util.Scanner;

    abstract class Students {
        int roll;
        long reg;

        void getinput() {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter Roll number: ");
            roll = sc.nextInt();
            System.out.println("Enter registration no: ");
            reg = sc.nextLong();
        }

        abstract void course();
    }

    class Kiitian extends Students {
        void course() {
            System.out.println("Course - B.Tech. (Computer Science & Engg)");
        }

        void display() {
            System.out.println("Rollno - " + roll);
            System.out.println("Registration no - " + reg);
            course();
        }
    }

    public class Abs {
        public static void main(String[] args) {
            Kiitian k = new Kiitian();


            k.getinput();
            k.display();
        }
    }


