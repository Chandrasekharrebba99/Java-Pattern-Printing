import java.util.*;
class main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        sc.close();
        if (num <= 0) {
            return;
        }

        for (int width = 1; width <= num; width++) {
            printRow(num, width);
        }
        for (int width = num - 1; width >= 1; width--) {
            printRow(num, width);
        }
    }

    private static void printRow(int size, int width) {
        System.out.println(" ".repeat(size - width) + "* ".repeat(width).trim());
    }
}
