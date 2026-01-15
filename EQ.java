package LAB4;
import java.util.Scanner;

class Student {
    int rollno;
    long regno;

    Student(int rollno, long regno) {
        this.rollno = rollno;
        this.regno = regno;
    }

    public boolean equals(Object obj) {
        Student s = (Student) obj;
        return this.rollno == s.rollno && this.regno == s.regno;
    }
}

public class EQ {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the First student details(Roll and Reg Number: ");

        int r1 = sc.nextInt();
        long g1 = sc.nextLong();
        System.out.println("Enter the another student details: ");

        int r2 = sc.nextInt();
        long g2 = sc.nextLong();

        Student s1 = new Student(r1, g1);
        Student s2 = new Student(r2, g2);

        if (s1.equals(s2))
            System.out.println("Both students are equal");
        else
            System.out.println("Both students are not equal");
    }
}
