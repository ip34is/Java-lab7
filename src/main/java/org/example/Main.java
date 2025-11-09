package org.example;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = 0;

        while (true) {
            System.out.print("Введіть верхню межу N (натуральне число, не більше 1000): ");
            try {
                n = Integer.parseInt(scanner.nextLine());
                if (n >= 1 && n <= 1000) {
                    break;
                } else {
                    System.out.println("Помилка: число має бути в діапазоні [1, 1000].");
                }
            } catch (NumberFormatException e) {
                System.out.println("Помилка: введіть коректне число.");
            }
        }

        long count = SuperPrimeFinder.countSuperPrimes(n);

        System.out.println("!!!!!!!!!!!!!!!!!!!!!!!!!Розділювальна смуга =)!!!!!!!!!!!!!!!!!!!!!!!!!");
        System.out.println("Загальна кількість надпростих чисел до " + n + ": " + count);

        scanner.close();
    }
}
