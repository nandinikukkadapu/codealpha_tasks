public class Student {

    private String name;
    private int marks;

    public Student(String name, int marks) {

        this.name = name;
        this.marks = marks;
    }

    public String getName() {

        return name;
    }

    public int getMarks() {

        return marks;
    }

    // Grade Method
    public String getGrade() {

        if (marks >= 90) {

            return "A";
        }

        else if (marks >= 75) {

            return "B";
        }

        else if (marks >= 60) {

            return "C";
        }

        else if (marks >= 40) {

            return "D";
        }

        else {

            return "F";
        }
    }
}