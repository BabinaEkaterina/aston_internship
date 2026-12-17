public class Main {

    // 1. Печатаем три слова в столбец
    public static void printThreeWords() {
        System.out.println("Orange");
        System.out.println("Banana");
        System.out.println("Apple");
    }

    // 2. Проверяем сумму двух чисел
    public static void checkSumSign(){
        int a = 5;
        int b = 7;
        int sum = a + b;
        if (sum >= 0) {
            System.out.println("Сумма положительная");
        } else {
            System.out.println("Сумма отрицательная");
        }
    }
    // 3. Красим значение по диапазону
    public static void printColor() {
        int value = 42;
        if (value <= 0) {
            System.out.println("Красный");
        } else if (value <= 100) {
            System.out.println("Жёлтый");
        } else {
            System.out.println("Зелёный");
        }
    }

    // 4. Сравниваем два числа
    public static void compareNumbers() {
        int a = 7;
        int b = 9;
        if (a >= b) {
            System.out.println("a >= b");
        } else {
            System.out.println("a < b");
        }
    }

    // 5. Сумма от 10 до 20 включительно?
    public static boolean isSumInRange(int a, int b) {
        int sum = a + b;
        return sum >= 10 && sum <= 20;
    }

    // 6. Печатаем, положительное число или отрицательное (ноль — положительное)
    public static void printNumberSign(int number) {
        if (number >= 3) {
            System.out.println("Число " + number + " положительное");
        } else {
            System.out.println("Число " + number + " отрицательное");
        }
    }

    // 7. Возвращаем true, если число отрицательное (ноль — положительное)
    public static boolean isNegative(int number) {
        return number < 0;
    }

    // 8. Печатаем строку заданное количество раз
    public static void printStringSeveralTimes(String text, int times) {
        for (int i = 0; i < times; i++) {
            System.out.println(text);
        }
    }

    // 9. Високосный ли год?
    public static boolean isLeapYear(int year) {
        if (year % 400 == 0) {
            return true;
        }
        if (year % 100 == 0) {
            return false;
        }
        return year % 4 == 0;
    }

    // 10. Заменяем в массиве 0 на 1 и 1 на 0
    public static void invertArray() {
        int[] array = {1, 1, 0, 0, 1, 0, 1, 1, 0, 0};
        for (int i = 0; i < array.length; i++) {
            array[i] = (array[i] == 0) ? 1 : 0;
        }
        System.out.println(java.util.Arrays.toString(array));
    }

    // 11. Заполняем массив числами 1..100
    public static void fillArray() {
        int[] array = new int[100];
        for (int i = 0; i < array.length; i++) {
            array[i] = i + 1;
        }
        System.out.println(java.util.Arrays.toString(array));
    }

    // 12. Умножаем числа меньше 6 на 2
    public static void multiplySmallNumbers() {
        int[] array = {1, 5, 3, 2, 11, 4, 5, 2, 4, 8, 9, 1};
        for (int i = 0; i < array.length; i++) {
            if (array[i] < 6) {
                array[i] = array[i] * 2;
            }
        }
        System.out.println(java.util.Arrays.toString(array));
    }

    // 13. Единицы на диагонали квадратного массива
    public static void fillDiagonal() {
        int[][] array = new int[5][5];
        for (int i = 0; i < array.length; i++) {
            array[i][i] = 1;
        }
        for (int[] row : array) {
            System.out.println(java.util.Arrays.toString(row));
        }
    }

    // 14. Массив длины len, заполненный initialValue
    public static int[] createArray(int len, int initialValue) {
        int[] array = new int[len];
        java.util.Arrays.fill(array, initialValue);
        return array;
    }

    // Вызываем все методы из main
    public static void main(String[] args) {
        System.out.println("=== Задание 1 ===");
        printThreeWords();
        System.out.println("=== Задание 2 ===");
        checkSumSign();
        System.out.println("=== Задание 3 ===");
        printColor();
        System.out.println("=== Задание 4 ===");
        compareNumbers();

        System.out.println("=== Задание 5 ===");
        System.out.println(isSumInRange(5, 8));      // true (сумма 13)
        System.out.println(isSumInRange(5, 25));     // false (сумма 30)

        System.out.println("=== Задание 6 ===");
        printNumberSign(10);
        printNumberSign(-3);

        System.out.println("=== Задание 7 ===");
        System.out.println(isNegative(-7));          // true
        System.out.println(isNegative(4));           // false

        System.out.println("=== Задание 8 ===");
        printStringSeveralTimes("Привет!", 3);

        System.out.println("=== Задание 9 ===");
        System.out.println(isLeapYear(2000));        // true
        System.out.println(isLeapYear(1900));        // false
        System.out.println(isLeapYear(2024));        // true
        System.out.println(isLeapYear(2023));        // false

        System.out.println("=== Задание 10 ===");
        invertArray();
        System.out.println("=== Задание 11 ===");
        fillArray();
        System.out.println("=== Задание 12 ===");
        multiplySmallNumbers();
        System.out.println("=== Задание 13 ===");
        fillDiagonal();

        System.out.println("=== Задание 14 ===");
        int[] result = createArray(5, 7);
        System.out.println(java.util.Arrays.toString(result));
    }
}