public class CPA1 {
    public static void main(String[] args) {

        String name = "HANNAH";
        String ID = "CTU351";
        String course = "COMPUTER PROGRAMMING";

        double ASSIGNMENT1 = 85;
        double ASSIGNMENT2 = 78;
        double FINALEXAM = 92;

        double total = ASSIGNMENT1 + ASSIGNMENT2 + FINALEXAM;
        double average = total / 3;

        char grade;
        if (average >= 80) grade = 'A';
        else if (average >= 70) grade = 'B';
        else if (average >= 60) grade = 'C';
        else if (average >= 50) grade = 'D';
        else grade = 'F';

        System.out.println("--- Student Grade Report ---");
        System.out.println("NAME            : " + name);
        System.out.println("STUDENT ID      : " + ID);
        System.out.println("COURSE          : " + course);
        System.out.println("ASSIGNMENT 1    : " + ASSIGNMENT1);
        System.out.println("ASSIGNMENT 2    : " + ASSIGNMENT2);
        System.out.println("FINAL EXAM      : " + FINALEXAM);
        System.out.println("TOTAL           : " + total);
        System.out.println("AVERAGE         : " + average);
        System.out.println("GRADE           : " + grade);
    }
}
