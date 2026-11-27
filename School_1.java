/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package school_1;

/**
 *
 * @author Ms
 */
import java.util.Scanner;

public class School_1 {

    

    

    public static void main(String[] args) {
        
   
        Scanner in = new Scanner(System.in);

        String[] names = new String[5];
        int[][] grades = new int[5][3];

        // Step 1: Enter students names and grades

        for (int i = 0; i < names.length; i++) {

            System.out.println("Enter student name:");
            names[i] = in.nextLine();

            for (int j = 0; j < grades[i].length; j++) {

                System.out.println("Enter grade for subject " + (j + 1) + ":");

                int grade = in.nextInt();

                while (grade < 0 || grade > 100) {

                    System.out.println("Invalid grade.");
                    System.out.println("Enter grade again:");

                    grade = in.nextInt();
                }

                grades[i][j] = grade;
            }

            in.nextLine();
        }

        // Step 2: Main Menu

        int choice;

        do {

            System.out.println("\n===== Main Menu =====");
            System.out.println("1. Show All Students Names");
            System.out.println("2. Show All Students Grades");
            System.out.println("3. Search Student by Name");
            System.out.println("4. Count Passed Students");
            System.out.println("0. Exit");

            System.out.println("Enter your choice:");
            choice = in.nextInt();
            in.nextLine();

            switch (choice) {

                case 1:

                    for (int i = 0; i < names.length; i++) {
                        System.out.println(names[i]);
                    }

                    break;

                case 2:

                    for (int i = 0; i < names.length; i++) {

                        System.out.println("Student: " + names[i]);

                        for (int j = 0; j < grades[i].length; j++) {
                            System.out.println("Subject " + (j + 1) + ": " + grades[i][j]);
                        }
                    }

                    break;

                case 3:

                    System.out.println("Enter student name to search:");
                    String searchName = in.nextLine();

                    boolean found = false;

                    for (int i = 0; i < names.length; i++) {

                        if (names[i].equalsIgnoreCase(searchName)) {

                            System.out.println("Student Found: " + names[i]);

                            for (int j = 0; j < grades[i].length; j++) {
                                System.out.println("Subject " + (j + 1) + ": " + grades[i][j]);
                            }

                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Student not found.");
                    }

                    break;

                case 4:

                    int passedCount = 0;

                    for (int i = 0; i < grades.length; i++) {

                        int sum = 0;

                        for (int j = 0; j < grades[i].length; j++) {
                            sum += grades[i][j];
                        }

                        double average = sum / 3.0;

                        if (average >= 50) {
                            passedCount++;
                        }
                    }

                    System.out.println("Passed Students: " + passedCount);

                    break;

                case 0:

                    System.out.println("Program Ended.");
                    break;

                default:

                    System.out.println("Invalid choice.");
            }

        } while (choice != 0);

        in.close();
    }
}


    

