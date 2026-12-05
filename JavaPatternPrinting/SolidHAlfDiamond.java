import java.util.*;

class main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        sc.close();
        if (num <= 0) {
            return;
        }
        for (int i = 1;i<=num;i++){
            String star = "* ".repeat(i);
            System.out.println(star);
        }
        for (int i = num - 1; i >= 1; i--) {
            String star = "* ".repeat(i);
            System.out.println(star);
        }
        
    }
}
