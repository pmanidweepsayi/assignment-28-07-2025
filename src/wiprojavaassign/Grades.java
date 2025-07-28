package wiprojavaassign;

public class Grades {
    public static void main(String[] args) {
        int totalStudents = 90;
        int totalBoys = 45;

        int totalGradeA = totalStudents / 2;  // 50% of total students
        int boysWithGradeA = 20;

        int girlsWithGradeA = totalGradeA - boysWithGradeA;

        System.out.println("Total number of girls who got grade A: " + girlsWithGradeA);
    }
}
