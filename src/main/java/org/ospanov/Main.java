package org.ospanov;

import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Введите выражение через пробел, например 12 + 3");

        try {
            double first = readNumber(input);
            String sign = input.next();
            double second = readNumber(input);

            Operation operation;
            switch (sign) {
                case "+" -> operation = new Addition();
                case "-" -> operation = new Subtraction();
                case "*" -> operation = new Multiplication();
                case "/" -> operation = new Division();
                default -> {
                    System.out.println("Доступные операции: + - * /");
                    return;
                }
            }

            double result = operation.calculate(first, second);
            System.out.println("Результат: " + result);
        } catch (NumberFormatException | NoSuchElementException e) {
            System.out.println("Введите два числа и знак между ними, например 12 + 3.");
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }
    }

    private static double readNumber(Scanner input) {
        String number = input.next().replace(',', '.');
        return Double.parseDouble(number);
    }
}
