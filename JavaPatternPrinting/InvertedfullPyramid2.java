import java.util.Scanner;
import java.util.StringJoiner;

class main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            int height = scanner.nextInt();
            for (int width = height; width > 0; width--) {
                StringJoiner row = new StringJoiner(" ");
                for (int number = 1; number <= width; number++) {
                    row.add(Integer.toString(number));
                }
                System.out.println(" ".repeat(height - width) + row);
            }
        }
    }
}
