import java.util.Scanner;
import java.util.StringJoiner;

class main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            int size = scanner.nextInt();
            if (size <= 0) {
                return;
            }

            int rowWidth = numbersThrough(size).length();
            for (int count = 1; count <= size; count++) {
                printRow(count, rowWidth);
            }
            for (int count = size - 1; count >= 1; count--) {
                printRow(count, rowWidth);
            }
        }
    }

    private static void printRow(int count, int rowWidth) {
        String numbers = numbersThrough(count);
        System.out.println(" ".repeat((rowWidth - numbers.length()) / 2) + numbers);
    }

    private static String numbersThrough(int count) {
        StringJoiner numbers = new StringJoiner(" ");
        for (int number = 1; number <= count; number++) {
            numbers.add(Integer.toString(number));
        }
        return numbers.toString();
    }
}
