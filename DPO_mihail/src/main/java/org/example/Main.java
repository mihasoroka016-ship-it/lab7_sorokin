package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String[] students = {"Иван", "Маша", "Петя", "Катя"};
        int[] marks = {4,5,3,5,2};

        int sum = 0;
        for(int i=0; i<marks.length; i++) {
            sum = sum + marks[i];
        }

        double average = sum / marks.length;
        System.out.println("Средний балл = " + average);

        System.out.println("Студенты и оценки:");
        for(int i=0; i<students.length; i++) {
            System.out.println(students[i] + " - " + marks[i]);
        }
    }
}