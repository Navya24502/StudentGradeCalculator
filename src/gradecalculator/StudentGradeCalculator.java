
package gradecalculator;

import java.util.Scanner;

public class StudentGradeCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String studentName;
        int m1, m2, m3, m4, m5;
        int total;
        double average;
        char grade;

        System.out.println("===== STUDENT GRADE CALCULATOR =====");

        System.out.print("Enter Student Name: ");
        studentName = sc.nextLine();

        System.out.print("Enter Marks for Subject 1: ");
        m1 = sc.nextInt();

        System.out.print("Enter Marks for Subject 2: ");
        m2 = sc.nextInt();

        System.out.print("Enter Marks for Subject 3: ");
        m3 = sc.nextInt();

        System.out.print("Enter Marks for Subject 4: ");
        m4 = sc.nextInt();

        System.out.print("Enter Marks for Subject 5: ");
        m5 = sc.nextInt();

        total = m1 + m2 + m3 + m4 + m5;

        average = total / 5.0;

        if (average >= 90) {
            grade = 'A';
        } else if (average >= 80) {
            grade = 'B';
        } else if (average >= 70) {
            grade = 'C';
        } else if (average >= 60) {
            grade = 'D';
        } else {
            grade = 'F';
        }

        System.out.println("\n===== RESULT =====");

        System.out.println("Student Name : " + studentName);
        System.out.println("Total Marks  : " + total);
        System.out.println("Average      : " + average);
        System.out.println("Grade        : " + grade);

        sc.close();
    }
}