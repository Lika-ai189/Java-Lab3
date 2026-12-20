package ru.ryabova.main;

import ru.ryabova.geometry.*;
import ru.ryabova.math.Fraction;
import ru.ryabova.math.Summable;
import ru.ryabova.structures.ImmutableList;

import java.util.Arrays;
import java.util.Locale;
import java.util.Scanner;

import static java.lang.Integer.parseInt;
import static java.lang.Math.pow;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("ЛАБОРАТОРНАЯ РАБОТА №3 (Вариант 1, Ryabova)");
        System.out.println("==========================================");

        while (true) {
            printMenu();
            int choice = readInt("Выберите пункт меню: ");

            switch (choice) {
                case 1:
                    task1_6();
                    break;
                case 2:
                    task1_12();
                    break;
                case 3:
                    task2_1();
                    break;
                case 4:
                    task3_5();
                    break;
                case 5:
                    task4_5();
                    break;
                case 6:
                    task5_1();
                    break;
                case 7:
                    task6_3();
                    break;
                case 8:
                    task7_3(args);
                    break;
                case 9:
                    task8_5();
                    break;
                case 0:
                    System.out.println("Выход из программы.");
                    scanner.close();
                    return;
                default:
                    System.out.println("Ошибка! Такого пункта меню нет.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n--- МЕНЮ ---");
        System.out.println("1 - Задание 1.6: Отдельные линии");
        System.out.println("2 - Задание 1.12: Квадрат и Ломаная");
        System.out.println("3 - Задание 2.1: Неизменяемый список");
        System.out.println("4 - Задание 3.5: Трёхмерная точка");
        System.out.println("5 - Задание 4.5: Гибкие точки");
        System.out.println("6 - Задание 5.1: Полиморфное сложение");
        System.out.println("7 - Задание 6.3: Сравнение линий");
        System.out.println("8 - Задание 7.3: Возведение в степень");
        System.out.println("9 - Задание 8.5: Клонирование линии");
        System.out.println("0 - Выход");
    }

    // Методы из задачи 5.1 и 7.3 в пакете ru.ryabova.main (задание 7.2)
    public static double sumAll(Summable... values) {
        double sum = 0.0;
        for (Summable value : values) {
            sum += value.toDouble();
        }
        return sum;
    }

    public static double power(String xString, String yString) {
        return pow(parseInt(xString), parseInt(yString));
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Ошибка! Введите целое число.");
            }
        }
    }

    private static int readPositiveInt(String prompt) {
        while (true) {
            int value = readInt(prompt);
            if (value > 0) {
                return value;
            }
            System.out.println("Ошибка! Число должно быть больше нуля.");
        }
    }

    private static String readString(String prompt, boolean allowEmpty) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            if (allowEmpty || !line.isEmpty()) {
                return line;
            }
            System.out.println("Ошибка! Строка не может быть пустой.");
        }
    }

    // 1.6
    private static void task1_6() {
        System.out.println("\n--- 1.6: Отдельные линии ---");
        int x1 = readInt("X1: ");
        int y1 = readInt("Y1: ");
        int x2 = readInt("X2: ");
        int y2 = readInt("Y2: ");

        Line line1 = new Line(x1, y1, x2, y2);
        Line line2 = new Line(x1, y1, x2, y2);

        System.out.println("line1: " + line1);
        System.out.println("line2: " + line2);
        System.out.println("Разные объекты точек? " + (line1.getStart() != line2.getStart()));

        int nx1 = readInt("Новый X1: ");
        int ny1 = readInt("Новый Y1: ");
        int nx2 = readInt("Новый X2: ");
        int ny2 = readInt("Новый Y2: ");

        line1.setStartCoordinates(nx1, ny1);
        line1.setEndCoordinates(nx2, ny2);

        System.out.println("line1 после изменения: " + line1);
        System.out.println("Начало line1: " + line1.getStart());
        System.out.println("Конец line1: " + line1.getEnd());
        System.out.println("line2 не изменилась: " + line2);
    }

    // 1.12
    private static void task1_12() {
        System.out.println("\n--- 1.12: Квадрат и Ломаная ---");
        int x = readInt("X угла: ");
        int y = readInt("Y угла: ");
        int side = readPositiveInt("Сторона: ");

        Square square = new Square(x, y, side);
        System.out.println(square);

        Polyline polyline = square.getPolyline();
        System.out.println("Ломаная: " + polyline);
        System.out.printf(Locale.US, "Длина: %.4f%n", polyline.getLength());

        int newX = readInt("Новый X последней точки: ");
        int newY = readInt("Новый Y последней точки: ");
        polyline.setPoint(polyline.getPoints().size() - 1, new Point2D(newX, newY));

        System.out.println("После сдвига: " + polyline);
        System.out.printf(Locale.US, "Новая длина: %.4f%n", polyline.getLength());

        try {
            square.setSide(0);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    // 2.1
    private static void task2_1() {
        System.out.println("\n--- 2.1: ImmutableList ---");
        int n = readInt("Сколько чисел в массиве? ");
        int[] array = new int[n];
        for (int i = 0; i < n; i++) {
            array[i] = readInt("Число #" + (i + 1) + ": ");
        }

        ImmutableList list1 = new ImmutableList(array);

        int k = readInt("Сколько чисел для varargs? ");
        Integer[] values = new Integer[k];
        for (int i = 0; i < k; i++) {
            values[i] = readInt("Varargs #" + (i + 1) + ": ");
        }
        ImmutableList list2 = new ImmutableList(values);

        ImmutableList list3 = new ImmutableList(list1);

        System.out.println("list1: " + list1);
        System.out.println("list2: " + list2);
        System.out.println("list3: " + list3);
        System.out.println("Пуст? " + list1.isEmpty() + ", размер: " + list1.size());

        if (!list1.isEmpty()) {
            int index = readInt("Индекс: ");
            System.out.println("Было: " + list1.get(index));
            int value = readInt("Новое значение: ");
            list1.set(index, value);
            System.out.println("Стало: " + list1);
        }

        System.out.println("Массив: " + Arrays.toString(list1.toArray()));
        int badIndex = readInt("Неверный индекс: ");
        try {
            list1.get(badIndex);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Ошибка индекса: " + e.getMessage());
        }
    }

    // 3.5
    private static void task3_5() {
        System.out.println("\n--- 3.5: Трёхмерная точка ---");
        int x = readInt("X: ");
        int y = readInt("Y: ");
        int z = readInt("Z: ");
        System.out.println("Создана точка: " + new Point3D(x, y, z));
    }

    // 4.5
    private static void task4_5() {
        System.out.println("\n--- 4.5: Гибкие точки ---");

        int x1 = readInt("1D X: ");
        String color1 = readString("Цвет (можно пусто): ", true);
        String time1 = readString("Время (можно пусто): ", true);
        FlexiblePoint point1 = new FlexiblePoint(x1, color1, time1);

        int x2 = readInt("2D X: ");
        int y2 = readInt("2D Y: ");
        String color2 = readString("Цвет (можно пусто): ", true);
        String time2 = readString("Время (можно пусто): ", true);
        FlexiblePoint point2 = new FlexiblePoint(x2, y2, color2, time2);

        int x3 = readInt("3D X: ");
        int y3 = readInt("3D Y: ");
        int z3 = readInt("3D Z: ");
        String color3 = readString("Цвет (можно пусто): ", true);
        String time3 = readString("Время (можно пусто): ", true);
        FlexiblePoint point3 = new FlexiblePoint(x3, y3, z3, color3, time3);

        System.out.println(point1);
        System.out.println(point2);
        System.out.println(point3);
    }

    // 5.1
    private static void task5_1() {
        System.out.println("\n--- 5.1: Полиморфное сложение ---");
        int count = readPositiveInt("Сколько слагаемых? ");

        Summable[] values = new Summable[count];
        for (int i = 0; i < count; i++) {
            String text = readString("Слагаемое #" + (i + 1) + " (например 2, 3/5, 2.3): ", false);
            values[i] = new Fraction(text);
        }

        System.out.printf(Locale.US, "Сумма = %.4f%n", sumAll(values));
    }

    // 6.3
    private static void task6_3() {
        System.out.println("\n--- 6.3: Сравнение линий ---");
        int ax1 = readInt("A X1: ");
        int ay1 = readInt("A Y1: ");
        int ax2 = readInt("A X2: ");
        int ay2 = readInt("A Y2: ");

        int bx1 = readInt("B X1: ");
        int by1 = readInt("B Y1: ");
        int bx2 = readInt("B X2: ");
        int by2 = readInt("B Y2: ");

        Line lineA = new Line(ax1, ay1, ax2, ay2);
        Line lineB = new Line(bx1, by1, bx2, by2);

        System.out.println("A: " + lineA);
        System.out.println("B: " + lineB);
        System.out.println("A.equals(B) = " + lineA.equals(lineB));
    }

    // 7.3
    private static void task7_3(String[] args) {
        System.out.println("\n--- 7.3: Возведение в степень ---");
        String x;
        String y;
        if (args.length >= 2) {
            x = args[0];
            y = args[1];
            System.out.println("Используются аргументы командной строки: " + x + " " + y);
        } else {
            x = readString("X (целое): ", false);
            y = readString("Y (целое): ", false);
        }
        try {
            System.out.printf(Locale.US, "%s ^ %s = %.4f%n", x, y, power(x, y));
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: нужны целые числа.");
        }
    }

    // 8.5
    private static void task8_5() {
        System.out.println("\n--- 8.5: Клонирование линии ---");
        int x1 = readInt("X1: ");
        int y1 = readInt("Y1: ");
        int x2 = readInt("X2: ");
        int y2 = readInt("Y2: ");

        Line original = new Line(x1, y1, x2, y2);
        Line copy = original.clone();

        System.out.println("Оригинал: " + original);
        System.out.println("Клон: " + copy);
        System.out.println("Разные ссылки? " + (original != copy));

        int nx = readInt("Новый X1 для клона: ");
        int ny = readInt("Новый Y1 для клона: ");
        copy.setStartCoordinates(nx, ny);

        System.out.println("Оригинал после изменения клона: " + original);
        System.out.println("Клон после изменения: " + copy);
    }
}