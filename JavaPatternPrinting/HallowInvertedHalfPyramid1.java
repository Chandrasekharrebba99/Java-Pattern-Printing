import java.util.Scanner;

class main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            int size = scanner.nextInt();
            if (size <= 0) {
                return;
            }

            int digits = Integer.toString(size).length();
            String cellFormat = "%" + digits + "s";
            for (int width = size; width > 0; width--) {
                StringBuilder row = new StringBuilder();
                for (int column = 1; column <= width; column++) {
                    if (column > 1) {
                        row.append(' ');
                    }
                    boolean onBorder = width == size || column == 1 || column == width;
                    row.append(String.format(cellFormat, onBorder ? Integer.toString(column) : ""));
                }
                System.out.println(row);
            }
        }
    }
}
