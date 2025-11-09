package org.example;

import java.util.function.IntPredicate;
import java.util.stream.IntStream;

public class SuperPrimeFinder {
    public static long countSuperPrimes(int limit) {

        IntPredicate isSuperPrime = n ->
                isPrime(n) && isPrime(reverseNumber(n));

        System.out.println("\n...Запуск потокової обробки чисел від 2 до " + limit + "...");

        return IntStream.rangeClosed(2, limit)
                .filter(isSuperPrime)
                .peek(superPrime -> System.out.println("Знайдено надпросте: " + superPrime))
                .count();
    }
    private static boolean isPrime(int number) {
        if (number <= 1) {
            return false;
        }
        return IntStream.rangeClosed(2, (int) Math.sqrt(number))
                .noneMatch(divisor -> number % divisor == 0);
    }

    private static int reverseNumber(int number) {
        String reversedString = new StringBuilder(String.valueOf(number))
                .reverse()
                .toString();
        return Integer.parseInt(reversedString);
    }
}