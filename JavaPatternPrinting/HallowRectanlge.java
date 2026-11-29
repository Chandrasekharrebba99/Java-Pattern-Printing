import java.util.*;
class main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int rows = sc.nextInt();
        int width = sc.nextInt();
        sc.close();
        if (rows < 0 || width < 0) {
            return;
        }

        String border = "+" + "-".repeat(width) + "+";
        String interior = "|" + " ".repeat(width) + "|";
        System.out.println(border);
        for (int row = 0; row < rows; row++) {
            System.out.println(interior);
        }
        System.out.println(border);
    }
}
