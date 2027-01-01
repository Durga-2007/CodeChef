import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int marks;

        marks = sc.nextInt();

        if (marks > 90) {
            System.out.println("A");
        }
        else if (marks > 70) {
            System.out.println("B");
        }
        else if (marks >= 40) {
            System.out.println("C");
        }
        else {
            System.out.println("F");
        }

        marks = sc.nextInt();

        if (marks > 90) {
            System.out.println("A");
        }
        else if (marks > 70) {
            System.out.println("B");
        }
        else if (marks >= 40) {
            System.out.println("C");
        }
        else {
            System.out.println("F");
        }

        marks = sc.nextInt();

        if (marks > 90) {
            System.out.println("A");
        }
        else if (marks > 70) {
            System.out.println("B");
        }
        else if (marks >= 40) {
            System.out.println("C");
        }
        else {
            System.out.println("F");
        }
    }
}