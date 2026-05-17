import java.util.ArrayList;

public class GradeManager {

    private ArrayList<Student> students;

    public GradeManager() {

        students = new ArrayList<>();
    }

    // Add Student
    public void addStudent(String name, int marks) {

        students.add(new Student(name, marks));
    }

    // Average
    public double getAverage() {

        if (students.size() == 0)
            return 0;

        int total = 0;

        for (Student s : students) {

            total += s.getMarks();
        }

        return (double) total / students.size();
    }

    // Highest
    public int getHighest() {

        int highest = Integer.MIN_VALUE;

        for (Student s : students) {

            if (s.getMarks() > highest) {

                highest = s.getMarks();
            }
        }

        return highest;
    }

    // Lowest
    public int getLowest() {

        int lowest = Integer.MAX_VALUE;

        for (Student s : students) {

            if (s.getMarks() < lowest) {

                lowest = s.getMarks();
            }
        }

        return lowest;
    }

    // Report
    public String getReport() {

        StringBuilder report = new StringBuilder();

        report.append("----- STUDENT REPORT -----\n\n");

        for (Student s : students) {

            report.append("Name: ")
                  .append(s.getName())
                  .append(" | Marks: ")
                  .append(s.getMarks())
                  .append(" | Grade: ")
                  .append(s.getGrade())
                  .append("\n");
        }

        report.append("\nAverage Marks: ")
              .append(getAverage());

        report.append("\nHighest Marks: ")
              .append(getHighest());

        report.append("\nLowest Marks: ")
              .append(getLowest());

        return report.toString();
    }
}