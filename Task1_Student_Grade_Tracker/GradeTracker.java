import java.util.ArrayList;

public class GradeTracker {

    // List to store all students
    private ArrayList<Student> students;

    // Constructor
    public GradeTracker() {
        students = new ArrayList<>();
    }

    // Method to add a student
    public void addStudent(String name, double marks) {
        students.add(new Student(name, marks));
    }

    public void displayStudents() {

    if (students.isEmpty()) {
        System.out.println("\nNo student records found.");
        return;
    }

    System.out.println("\n===== Student Report =====");

    for (Student student : students) {
        System.out.println("Name  : " + student.getName());
        System.out.println("Marks : " + student.getMarks());
        System.out.println("--------------------------");
    }

    System.out.printf("Average Marks : %.2f%n", calculateAverage());
    System.out.printf("Highest Marks : %.2f%n", findHighestMarks());
    System.out.printf("Lowest Marks  : %.2f%n", findLowestMarks());
}

// Method to calculate average marks
public double calculateAverage() {

    if (students.isEmpty()) {
        return 0;
    }

    double total = 0;

    for (Student student : students) {
        total += student.getMarks();
    }

    return total / students.size();
}

// Method to find highest marks
public double findHighestMarks() {

    if (students.isEmpty()) {
        return 0;
    }

    double highest = students.get(0).getMarks();

    for (Student student : students) {

        if (student.getMarks() > highest) {
            highest = student.getMarks();
        }

    }

    return highest;
}

// Method to find lowest marks
public double findLowestMarks() {

    if (students.isEmpty()) {
        return 0;
    }

    double lowest = students.get(0).getMarks();

    for (Student student : students) {

        if (student.getMarks() < lowest) {
            lowest = student.getMarks();
        }

    }

    return lowest;
}

}