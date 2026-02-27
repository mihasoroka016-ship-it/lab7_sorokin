package org.example;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        String[] students = {"Иван", "Маша", "Петя", "Катя"};
        int[] marks = {4, 5, 3, 5};  // убрали лишнюю оценку, теперь 4 штуки

        // Проверка на пустой массив оценок
        if (marks.length == 0) {
            System.out.println("Нет оценок для расчёта среднего балла.");
            return;
        }

        // Подсчёт суммы оценок
        int total = 0;
        for (int mark : marks) {
            total += mark;
        }

        // Среднее с правильным приведением к double
        double average = (double) total / marks.length;

        // Красивый вывод среднего балла
        System.out.printf("Средний балл: %.2f%n", average);
        System.out.println();

        // Вывод студентов и их оценок (с учётом возможной разной длины массивов)
        System.out.println("Студенты и оценки:");
        int limit = Math.min(students.length, marks.length);

        for (int i = 0; i < limit; i++) {
            System.out.printf("%-10s - %d%n", students[i], marks[i]);
        }

        // Если оценок больше, чем студентов — предупреждаем
        if (marks.length > students.length) {
            System.out.println("Предупреждение: найдены лишние оценки без студентов.");
        }
    }
}
