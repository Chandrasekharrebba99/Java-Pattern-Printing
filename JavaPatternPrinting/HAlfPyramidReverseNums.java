import java.util.Scanner;
import java.util.StringJoiner;

class main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            int start = scanner.nextInt();
            int height = scanner.nextInt();
            if (height <= 0) {
                return;
            }

            long next = start + (long) height * (height + 1L) / 2 - 1;
            for (int row = 0; row < height; row++) {
                StringJoiner numbers = new StringJoiner(" ");
                for (int column = 0; column <= row; column++) {
                    numbers.add(Long.toString(next--));
                }
                System.out.println(numbers);
            }
        }
    }
}
