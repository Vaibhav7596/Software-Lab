public class StudentGrade {

    public static void main(String[] args) {
        int m = 72;

        if (m >= 90) {
            System.out.println("Grade A");
        } else if (m >= 75) {
            System.out.println("Grade B");
        } else if (m >= 60) {
            System.out.println("Grade C");
        } else if (m >= 40) {
            System.out.println("Grade D");
        } else {
            System.out.println("Fail");
        }
    }
}

public class StudentGrade {

    public static void main(String[] args) {
        int marks = 72;
        String grade = calculateGrade(marks);
        System.out.println(grade);
    }

    public static String calculateGrade(int marks) {
        if (marks >= 90) return "Grade A";
        if (marks >= 75) return "Grade B";
        if (marks >= 60) return "Grade C";
        if (marks >= 40) return "Grade D";
        return "Fail";
    }
}
