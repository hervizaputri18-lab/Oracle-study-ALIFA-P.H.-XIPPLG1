
import java.util.Scanner;

public class MountvilleUniversity {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Are you valedictorian or salutatorian? (true/false): ");
        boolean topStudent = input.nextBoolean();

        System.out.print("Enter school enrollment: ");
        int students = input.nextInt();

        System.out.print("Enter GPA: ");
        double gpa = input.nextDouble();

        System.out.print("Enter SAT score: ");
        int sat = input.nextInt();

        boolean accepted =
                (topStudent && students >= 1400) ||
                (gpa >= 4.0 && sat >= 1100) ||
                (gpa >= 3.5 && sat >= 1300) ||
                (gpa >= 3.0 && sat >= 1500);

        if (accepted) {
            System.out.println("Congratulations! You are accepted.");
        } else {
            System.out.println("Sorry, you are not accepted.");
        }

        input.close();
    }
}
