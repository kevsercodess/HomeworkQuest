package com.mycompany.homeworkquest;

import java.util.Scanner;

public class HomeworkQuest {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice = 0;
        int score = 0;
        while (choice != 3) {
            System.out.println("Welcome to Homework Quest");
            System.out.println("1. Start Homework");
            System.out.println("2. Show Score");
            System.out.println("3. Exit");

            System.out.print("Choose an option: ");
            choice = input.nextInt();

            if (choice == 1) {
                System.out.println("Question 1");
                System.out.println("5+3=? ");
                int answer = input.nextInt();
                if (answer == 8 ){
                 System.out.println("correct + 10 points ");
                  score = score + 10;
                } else {  
                    
                 System.out.println("wrong answer!");
                         }
                 System.out.println("Question 2");
                 System.out.println("10 - 4 = ?");
                 int answer2 = input.nextInt();

                if (answer2 == 6) {
                 System.out.println("correct + 10 points ");
                 score = score + 10;
                  } else {
                 System.out.println("wrong answer!");
                   }
                {System.out.println("Question 3");
                 System.out.println("6 x 3 = ?");
                 int answer3 = input.nextInt();

                 if (answer3 == 18) {
                 System.out.println("correct + 10 points");
                 score = score + 10;
                 } else 

                  System.out.println("wrong answer!");
                  }
                {System.out.println("Question 4");
                 System.out.println("8 x 6 = ?");
                 int answer4 = input.nextInt();

                 if (answer4 == 48) {
                 System.out.println("correct + 10 points");
                 score = score + 10;
                 } else 

                  System.out.println("wrong answer!");
                  }
                 {System.out.println("Question 5");
                 System.out.println("12/4 = ?");
                 int answer5 = input.nextInt();

                 if (answer5 == 3) {
                 System.out.println("correct + 10 points");
                 score = score + 10;
                 } else 

                  System.out.println("wrong answer!");
                  }
                  System.out.println("Homework finished!");
                System.out.println("Your total score is " + score);
            } else if (choice == 2) {
                System.out.println("Your score is " + score);
            } else if (choice == 3) {
                System.out.println("your score is" + score);
            } else if (choice == 4) {
                System.out.println("your score is" + score);
            } else if (choice == 5) {
                System.out.println("Homework finished!");
                System.out.println("Your total score is " + score);
                System.out.println("Invalid Option.");
            }

            System.out.println();
        }

        input.close();
    }
}
   
