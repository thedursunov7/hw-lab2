package Lab2;

import java.util.ArrayList;
import java.util.Scanner;

public class lab2 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name;
        String answer;
        do {
            System.out.println("enter student's name: ");
            name = sc.nextLine();
            ArrayList<String> subjects = new ArrayList<>();
            ArrayList<Integer> grades = new ArrayList<>();
            System.out.println("enter an amount of subjects: ");
            int amount = sc.nextInt();
            sc.nextLine();
            for (int i = 1; i <= amount; i++) {
                System.out.println("Enter a subject " + i + ":");
                String subject = sc.nextLine();
                subjects.add(subject);

                        System.out.println("Enter grade for " + subject + ":");
                        int grade = sc.nextInt();
                        grades.add(grade);

                        sc.nextLine();
                    }
                    double sum = 0;
                    for (int i = 0; i < grades.size(); i++) {
                        sum += grades.get(i);

                    }
                    double average = sum / grades.size();
                    System.out.println("Student: " + name);

                    for (int i = 0; i < subjects.size(); i++) {
                        System.out.println(subjects.get(i) + ": " + grades.get(i));


                    }
                    System.out.println("average grade is : " + average);

                    System.out.println("do you want to enter another student? Y/N: ");
                    answer = sc.nextLine().toLowerCase().trim();
        } while (answer.equals("yes") || answer.equals("y"));
                System.out.println("Finish");
    }

}