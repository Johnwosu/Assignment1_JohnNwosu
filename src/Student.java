public class Student {

    // Public attributes as required
    public String name;
    public double assignment1;
    public double assignment2;

    // Constructor
    public Student(String name, double assignment1, double assignment2) {
        this.name = name;
        this.assignment1 = assignment1;
        this.assignment2 = assignment2;
    }

    // Returns total of both assignments
    public double getTotal() {
        return assignment1 + assignment2;
    }

    // Outputs student details
    public void outputStudentDetails() {
        System.out.printf(
                "%-15s\tAssignment1 – %.0f\t\tAssignment2 – %.0f\t\tTotal – %.0f%n",
                name, assignment1, assignment2, getTotal()
        );
    }
}
