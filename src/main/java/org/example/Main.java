package org.example;

import java.math.BigDecimal;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Задача 1.
        System.out.print("Введите радиус круга, площадь которого хотите узнать: ");
        try {
            double radius = scanner.nextDouble();
            Circle circle = new Circle(radius);
            System.out.println(circle);
        } catch (IllegalArgumentException | ArithmeticException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        //Задача 2.
        System.out.print("Введите сумму в долларах: ");
        BigDecimal dollars = scanner.nextBigDecimal();
        try{
            BigDecimal euros = CurrencyConverter.convertToEuros(dollars);
            System.out.println(euros);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        // Задача 3.
        System.out.print("Введите размер массива: ");
        int length = scanner.nextInt();
        try {
            MaxNumber maxNumber = new MaxNumber(length);
            System.out.println(maxNumber.findMaxNumber());
        } catch (IllegalStateException | IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        // Задача 4.
        MatrixSorting matrixSorting = new MatrixSorting(5, 5);
        System.out.println(matrixSorting.getDiagonalElementsString());

        // Задача 5.
        System.out.println("Введите строку, в которой необходимо убрать пробелы:");
        String fullString = scanner.nextLine();
        WhitespaceTrimming whitespaceTrimming = new WhitespaceTrimming();
        System.out.println(whitespaceTrimming.removeAllSpaces(fullString));

        // Задача 6.
        System.out.println("Введите свой возраст: ");
        int age = scanner.nextInt();
        try {
            AgeChecking ageChecking = new AgeChecking(age);
            System.out.println(ageChecking.ageChecker());
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
        scanner.close();
    }
}