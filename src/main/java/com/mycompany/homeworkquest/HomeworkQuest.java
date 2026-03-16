package com.mycompany.homeworkquest;

import java.util.Scanner;

public class HomeworkQuest {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice = 0;
        int score = 0;

        while (choice != 2) {
            System.out.println("==================================");
            System.out.println("         HOMEWORK QUEST");
            System.out.println("==================================");
            System.out.println("Welcome to HomeworkQuest!");
            System.out.println("1. Start Homework");
            System.out.println("2. Exit");
            System.out.print("Choose an option: ");

            choice = input.nextInt();
            System.out.println();

            if (choice == 1) {
                score = 0;

                System.out.println("Question 1");
                System.out.println("5 + 3 = ?");
                int answer1 = input.nextInt();
                if (answer1 == 8) {
                    System.out.println("Correct! +10 points");
                    score = score + 10;
                } else {
                    System.out.println("Wrong answer!");
                }

                System.out.println();
                System.out.println("Question 2");
                System.out.println("10 - 4 = ?");
                int answer2 = input.nextInt();
                if (answer2 == 6) {
                    System.out.println("Correct! +10 points");
                    score = score + 10;
                } else {
                    System.out.println("Wrong answer!");
                }

                System.out.println();
                System.out.println("Question 3");
                System.out.println("6 x 3 = ?");
                int answer3 = input.nextInt();
                if (answer3 == 18) {
                    System.out.println("Correct! +10 points");
                    score = score + 10;
                } else {
                    System.out.println("Wrong answer!");
                }

                System.out.println();
                System.out.println("Question 4");
                System.out.println("8 x 6 = ?");
                int answer4 = input.nextInt();
                if (answer4 == 48) {
                    System.out.println("Correct! +10 points");
                    score = score + 10;
                } else {
                    System.out.println("Wrong answer!");
                }

                System.out.println();
                System.out.println("Question 5");
                System.out.println("12 / 4 = ?");
                int answer5 = input.nextInt();
                if (answer5 == 3) {
                    System.out.println("Correct! +10 points");
                    score = score + 10;
                } else {
                    System.out.println("Wrong answer!");
                }

                System.out.println();
                System.out.println("Question 6");
                System.out.println("7 + 9 = ?");
                int answer6 = input.nextInt();
                if (answer6 == 16) {
                    System.out.println("Correct! +10 points");
                    score = score + 10;
                } else {
                    System.out.println("Wrong answer!");
                }

                System.out.println();
                System.out.println("Question 7");
                System.out.println("15 - 7 = ?");
                int answer7 = input.nextInt();
                if (answer7 == 8) {
                    System.out.println("Correct! +10 points");
                    score = score + 10;
                } else {
                    System.out.println("Wrong answer!");
                }

                System.out.println();
                System.out.println("Question 8");
                System.out.println("9 x 2 = ?");
                int answer8 = input.nextInt();
                if (answer8 == 18) {
                    System.out.println("Correct! +10 points");
                    score = score + 10;
                } else {
                    System.out.println("Wrong answer!");
                }

                System.out.println();
                System.out.println("Question 9");
                System.out.println("20 / 5 = ?");
                int answer9 = input.nextInt();
                if (answer9 == 4) {
                    System.out.println("Correct! +10 points");
                    score = score + 10;
                } else {
                    System.out.println("Wrong answer!");
                }

                System.out.println();
                System.out.println("Question 10");
                System.out.println("14 + 6 = ?");
                int answer10 = input.nextInt();
                if (answer10 == 20) {
                    System.out.println("Correct! +10 points");
                    score = score + 10;
                } else {
                    System.out.println("Wrong answer!");
                }

                System.out.println();
                System.out.println("Homework finished!");
                System.out.println("Your total score is: " + score + " out of 100");
                System.out.println();

            } else if (choice == 2) {
                System.out.println("Thank you for playing HomeworkQuest!");
                System.out.println("Goodbye!");
            } else {
                System.out.println("Invalid option. Please choose 1 or 2.");
            }

            System.out.println();
        }

        input.close();
    }
}
