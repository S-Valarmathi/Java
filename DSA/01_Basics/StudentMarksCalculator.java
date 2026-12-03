
import java.util.Scanner;

public class StudentMarksCalculator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("----- STUDENT MARKS CALCULATOR -----");

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Register Number: ");
        int registerNumber = sc.nextInt();

        System.out.print("Enter Tamil Mark: ");
        int tamil = sc.nextInt();

        System.out.print("Enter English Mark: ");
        int english = sc.nextInt();

        System.out.print("Enter Maths Mark: ");
        int maths = sc.nextInt();

        System.out.print("Enter Science Mark: ");
        int science = sc.nextInt();

        System.out.print("Enter Computer Science Mark: ");
        int computerScience = sc.nextInt();

        int total = tamil + english + maths + science + computerScience;

        double average = total / 5.0;

        double percentage = (total / 500.0) * 100;

        System.out.println("\n---------- RESULT ----------");

        System.out.println("Student Name: " + name);
        System.out.println("Register Number: " + registerNumber);

        System.out.println("Total Marks: " + total);
        System.out.println("Average: " + average);
        System.out.println("Percentage: " + percentage + "%");

        if (tamil >= 35 && english >= 35 &&
            maths >= 35 && science >= 35 &&
            computerScience >= 35) {

            System.out.println("Result: PASS");

        } else {
            System.out.println("Result: FAIL");
        }

        System.out.println("----------------------------");

        sc.close();
    }
}
