public class Course {

    // Public attributes
    public String courseName;
    public Student[] students;

    // Constructor
    public Course(String courseName, int numberOfStudents) {
        this.courseName = courseName;
        students = new Student[numberOfStudents];
    }

    // Calculate average for Assignment 1
    public double getAssignment1Average() {
        double total = 0;
        for (Student s : students) {
            total += s.assignment1;
        }
        return total / students.length;
    }

    // Calculate average for Assignment 2
    public double getAssignment2Average() {
        double total = 0;
        for (Student s : students) {
            total += s.assignment2;
        }
        return total / students.length;
    }

    // Average of both assignments
    public double getOverallAverage() {
        return (getAssignment1Average() + getAssignment2Average()) / 2;
    }

    // Course rating based on overall average
    public char getCourseRating() {
        double avg = getOverallAverage();

        if (avg >= 90) return 'A';
        else if (avg >= 80) return 'B';
        else if (avg >= 70) return 'C';
        else if (avg >= 60) return 'D';
        else return 'F';
    }

    // Outputs course statistics
    public void outputCourseStats() {
        System.out.printf(
                "%s : Assignment1 – %.0f\tAssignment2 – %.0f\t\tAverage – %.0f\tCourse Rating: %c%n",
                courseName,
                getAssignment1Average(),
                getAssignment2Average(),
                getOverallAverage(),
                getCourseRating()
        );
    }

    // Outputs all students in the course
    public void outputStudentReport() {
        System.out.println(courseName);
        for (Student s : students) {
            s.outputStudentDetails();
        }
        System.out.println();
    }
}

