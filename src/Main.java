import java.util.Scanner;

import static java.lang.System.in;
import static java.lang.System.setOut;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {


                Scanner input = new Scanner(System.in);

                String[] names = new String[5];
                double[][] grades = new double[5][3];


                for (int i = 0; i < 5; i++) {

                    System.out.print("Enter Student Name " + (i + 1) + ": ");
                    names[i] = input.next();

                    for (int j = 0; j < 3; j++) {

                        while (true) {

                            System.out.print("Enter Grade of Subject " + (j + 1) + ": ");
                            double grade = input.nextDouble();

                            if (grade >= 0 && grade <= 100) {
                                grades[i][j] = grade;
                                break;
                            } else {
                                System.out.println("Invalid grade, enter again.");
                            }

                        }

                    }

                    System.out.println();

                }

                // =======================
                // Menu
                // =======================

                int choice;

                do {

                    System.out.println("\n========== MENU ==========");
                    System.out.println("1. Show All Students Names");
                    System.out.println("2. Show All Students Grades");
                    System.out.println("3. Search Student By Name");
                    System.out.println("4. Count Passed Students");
                    System.out.println("5. Average For Each Subject");
                    System.out.println("6. Highest Grade In Each Subject");
                    System.out.println("7. Display Letter Grades");
                    System.out.println("0. Exit");
                    System.out.print("Choose: ");

                    choice = input.nextInt();

                    switch (choice) {

                        // ======================
                        // Show Names
                        // ======================

                        case 1:

                            System.out.println("\nStudents:");

                            for (int i = 0; i < 5; i++) {
                                System.out.println(names[i]);
                            }

                            break;


                        case 2:

                            System.out.println();

                            for (int i = 0; i < 5; i++) {

                                System.out.print(names[i] + " : ");

                                for (int j = 0; j < 3; j++) {

                                    System.out.print(grades[i][j] + " ");

                                }

                                System.out.println();
                            }

                            break;


                        case 3:

                            System.out.print("Enter Student Name: ");
                            String search = input.next();

                            boolean found = false;

                            for (int i = 0; i < 5; i++) {

                                if (names[i].equalsIgnoreCase(search)) {

                                    found = true;

                                    System.out.println("Name : " + names[i]);

                                    for (int j = 0; j < 3; j++) {

                                        System.out.println("Subject " + (j + 1) + " = " + grades[i][j]);

                                    }

                                }

                            }

                            if (!found) {
                                System.out.println("Student Not Found.");
                            }

                            break;

                        case 4:

                            int passed = 0;

                            for (int i = 0; i < 5; i++) {

                                boolean pass = true;

                                for (int j = 0; j < 3; j++) {

                                    if (grades[i][j] < 50) {

                                        pass = false;
                                        break;

                                    }

                                }

                                if (pass) {
                                    passed++;
                                }

                            }

                            System.out.println("Passed Students = " + passed);

                            break;



                        case 5:

                            for (int j = 0; j < 3; j++) {

                                double sum = 0;

                                for (int i = 0; i < 5; i++) {

                                    sum += grades[i][j];

                                }

                                System.out.println("Average Subject " + (j + 1) + " = " + (sum / 5));

                            }

                            break;


                        case 6:

                            for (int j = 0; j < 3; j++) {

                                double max = grades[0][j];

                                for (int i = 1; i < 5; i++) {

                                    if (grades[i][j] > max) {

                                        max = grades[i][j];

                                    }

                                }

                                System.out.println("Highest Grade Subject " + (j + 1) + " = " + max);

                            }

                            break;



                        case 7:

                            for (int i = 0; i < 5; i++) {

                                System.out.println("\n" + names[i]);

                                for (int j = 0; j < 3; j++) {

                                    double grade = grades[i][j];
                                    char letter;

                                    if (grade >= 85)
                                        letter = 'A';
                                    else if (grade >= 75)
                                        letter = 'B';
                                    else if (grade >= 65)
                                        letter = 'C';
                                    else if (grade >= 50)
                                        letter = 'D';
                                    else
                                        letter = 'F';

                                    System.out.println("Subject " + (j + 1) + " : " + grade + " -> " + letter);

                                }

                            }

                            break;


                        case 0:

                            System.out.println("Program Ended.");
                            break;

                        default:

                            System.out.println("Invalid Choice.");

                    }

                } while (choice != 0);

                input.close();

            }
        }