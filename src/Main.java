import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Programming IT Courses");
        System.out.println("\nCOURSE ENTRY");
        System.out.println("================================");

        // Create array for 2 courses
        Course[] courses = new Course[2];

        // Get course names
        for (int i = 0; i < courses.length; i++) {
            System.out.print("Enter name for course # " + (i + 1) + ": ");
            String courseName = input.nextLine();
            courses[i] = new Course(courseName, 6);
        }

        System.out.println("\nStudent Entry");
        System.out.println("================================");

        // Student entry
        for (Course course : courses) {
            System.out.println("Enter students for " + course.courseName + ":");

            for (int i = 0; i < course.students.length; i++) {

                System.out.print("Enter name for student # " + (i + 1) + ": ");
                String studentName = input.nextLine();

                double a1 = getValidMark(input, "Enter Assignment1 mark for " + studentName + ": ");
                double a2 = getValidMark(input, "Enter Assignment2 mark for " + studentName + ": ");

                course.students[i] = new Student(studentName, a1, a2);
            }
        }

        // Course report
        System.out.println("\nREPORT: Stats per Course");
        System.out.println("================================");
        for (Course course : courses) {
            course.outputCourseStats();
        }

        // Student report
        System.out.println("\nREPORT: Stats per student");
        System.out.println("================================");
        for (Course course : courses) {
            course.outputStudentReport();
        }

        input.close();
    }

    // Input validation method
    public static double getValidMark(Scanner input, String prompt) {
        double mark;

        while (true) {
            System.out.print(prompt);
            mark = input.nextDouble();
            input.nextLine(); // clear buffer

            if (mark >= 0 && mark <= 100) {
                break;
            } else {
                System.out.println("Invalid mark. Enter a value between 0 and 100.");
            }
        }
        return mark;
    }
}
