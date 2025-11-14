package org.example;


import java.util.Scanner;

import static java.lang.Math.abs;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner (System.in);

        int count = readCount(scanner);
        if (count < 0) {
            System.out.println("Inpur error. Size <= 0");
            return;
        }

        int[] numbers = readNumbers(scanner, count);
        int[] matchingNumbers = findNumbersWithSameFirstLastDigits(numbers);

        printResult(matchingNumbers);

        scanner.close();

    }

    private static int readCount(Scanner scanner) {
        System.out.println("Enter the number of numbers: ");

        while (!scanner.hasNextInt()) {
            System.out.println("Could not parse a number. Please, try again");
            scanner.next();
            System.out.println("Enter the number of numbers: ");
        }
        return scanner.nextInt();
    }

    private static int[] readNumbers(Scanner scanner, int count) {
        int[] numbers = new int[count];
        int index = 0;

        System.out.println("Enter " + count + " numbers");

        while (index < count) {
            System.out.println("Enter numbers " + (index + 1) + ":");

          if (!scanner.hasNextInt()) {
              System.out.println("Could not parse a number. Please, try again");
              scanner.next();
              continue;
          }
            numbers[index] = scanner.nextInt();
            index++;
        }
        return numbers;
    }

    private static boolean hasSameFirstLastDigits(int number) {
        int absNumber = Math.abs(number);
        int lastDigits = absNumber % 10;
        int firstDigits = absNumber;

        while (firstDigits > 10) {
            firstDigits /= 10;
        }
        return firstDigits == lastDigits;
    }

    private static int[] findNumbersWithSameFirstLastDigits(int[] numbers) {
        int count = 0;

        for (int i = 0; i < numbers.length; i++) {
            if (hasSameFirstLastDigits(numbers[i])){
                count++;
            }
        }
        int[] result = new int[count];
        int index = 0;

        for (int i = 0; i < numbers.length; i++) {
            if (hasSameFirstLastDigits(numbers[i])){
                result[index] = numbers[i];
                index++;
            }
        }
        return result;
    }

    private static void printResult(int[] matchingNumbers) {
        if (matchingNumbers.length == 0) {
            System.out.println("There are no such digits");
        } else {
            System.out.println("Number with same first and last digit: ");
            for (int number : matchingNumbers) {
                System.out.print(number + " ");
            }
            System.out.println();
        }
    }

}