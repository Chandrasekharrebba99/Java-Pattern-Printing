import java.util.Scanner;
import java.util.StringJoiner;

class main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            int height = scanner.nextInt();
            if (height <= 0) {
                return;
            }

            int digits = Integer.toString(height).length();
            for (int count = 1; count <= height; count++) {
                StringJoiner row = new StringJoiner(" ");
                for (int number = 1; number <= count; number++) {
                    String value = Integer.toString(number);
                    row.add(" ".repeat(digits - value.length()) + value);
                }
                int indent = (height - count) * (digits + 1) / 2;
                System.out.println(" ".repeat(indent) + row);
            }
        }
    }
}
