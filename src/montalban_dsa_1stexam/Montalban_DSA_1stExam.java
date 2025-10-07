
package montalban_dsa_1stexam;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Montalban_DSA_1stExam {

    public static void main(String[] args) {
        Scanner List = new Scanner(System.in);

        int numberOfStudents = 0;

  
        while (true) {
            try {
                System.out.print("ENTER NUMBER OF STUDENTS: ");
                numberOfStudents = List.nextInt();
                List.nextLine();
                if (numberOfStudents <= 0) {
                    System.out.println("Number of students must be greater than zero.\n");
                    continue;
                }
                break;
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a valid number.\n");
                List.nextLine();
            }
        }

        String[] Fullname = new String[numberOfStudents];
        String[] Address = new String[numberOfStudents];
        int[] Gradelevel = new int[numberOfStudents];
        String[] Gender = new String[numberOfStudents];
        double[] GWA = new double[numberOfStudents];
        String[] Remarks = new String[numberOfStudents];

        System.out.println("\nStudent Enrollment");

        for (int i = 0; i < numberOfStudents; i++) {
            System.out.println("\nStudent " + (i + 1) + ":");

            System.out.print("Enter Full Name: ");
            Fullname[i] = List.nextLine();

            System.out.print("Enter Address: ");
            Address[i] = List.nextLine();

            // Grade Level input with validation
            while (true) {
                try {
                    System.out.print("Enter Grade Level: ");
                    Gradelevel[i] = List.nextInt();
                    List.nextLine();
                    break;
                } catch (InputMismatchException e) {
                    System.out.println("Invalid input. Please enter a valid grade level (number).");
                
                }
            }

            System.out.print("Enter Gender: ");
            Gender[i] = List.nextLine();

          
            while (true) {
                try {
                    System.out.print("Enter GWA: ");
                    GWA[i] = List.nextDouble();
                    List.nextLine();
                    break;
                } catch (InputMismatchException e) {
                    System.out.println("Invalid input. Please enter a valid number for GWA.");
                    List.nextLine();
                }
            }

            Remarks[i] = (GWA[i] <= 75) ? "Failed" : "Passed";
        }

    
        System.out.println("\nStudent Records");
        for (int i = 0; i < numberOfStudents; i++) {
            System.out.println("\nStudent " + (i + 1) + ":");
            System.out.println("Full Name: " + Fullname[i]);
            System.out.println("Address: " + Address[i]);
            System.out.println("Grade Level: " + Gradelevel[i]);
            System.out.println("Gender: " + Gender[i]);
            System.out.println("GWA: " + GWA[i] + "%");
            System.out.println("Remarks: " + Remarks[i]);
        }

        List.close();
    }
}