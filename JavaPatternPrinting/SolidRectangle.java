import java.util.*;
class main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int M = sc.nextInt();
        sc.close();
        if (N <= 0 || M <= 0) {
            return;
        }
        String row = "* ".repeat(M).trim();
        for (int i = 0; i < N; i++) {
            System.out.println(row);
        }
    }
}
