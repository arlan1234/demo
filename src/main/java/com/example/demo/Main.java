package com.example.demo;

import com.example.demo.model.StrengthWorkout;
import com.example.demo.model.CardioWorkout;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Fitness Tracker Console Demo (Assignment 1-2) ===");
        System.out.println("Введите имя пользователя для создания тренировок:");
        String username = scanner.nextLine();

        System.out.println("\nСоздаём примеры тренировок для " + username + "\n");

        // Силовые тренировки
        StrengthWorkout strength1 = new StrengthWorkout("Bench Press", 8, 45, 4);
        StrengthWorkout strength2 = new StrengthWorkout("Squats", 9, 50, 5);

        // Кардио тренировки
        CardioWorkout cardio1 = new CardioWorkout("Morning Run", 6, 30, true);
        CardioWorkout cardio2 = new CardioWorkout("Cycling", 5, 40, false);

        // Вывод
        System.out.println("Силовые тренировки:");
        System.out.println("1. " + strength1);
        System.out.println("2. " + strength2);

        System.out.println("\nКардио тренировки:");
        System.out.println("1. " + cardio1);
        System.out.println("2. " + cardio2);

        // Сравнение объектов
        System.out.println("\nСравнение объектов:");
        System.out.println("strength1 == strength2? " + (strength1 == strength2));
        System.out.println("strength1.equals(strength2)? " + strength1.equals(strength2));

        StrengthWorkout sameStrength = new StrengthWorkout("Bench Press", 8, 45, 4);
        System.out.println("strength1.equals(sameStrength)? " + strength1.equals(sameStrength));

        // Интерактив: поиск по сложности
        System.out.print("\nВведите минимальную сложность для поиска (1-10): ");
        int minDiff = scanner.nextInt();

        System.out.println("\nТренировки со сложностью >= " + minDiff + ":");
        if (strength1.getDifficulty() >= minDiff) System.out.println(strength1);
        if (strength2.getDifficulty() >= minDiff) System.out.println(strength2);
        if (cardio1.getDifficulty() >= minDiff) System.out.println(cardio1);
        if (cardio2.getDifficulty() >= minDiff) System.out.println(cardio2);

        scanner.close();
        System.out.println("\nДемонстрация завершена. Готов к работе с базой данных и REST API.");
    }
}
