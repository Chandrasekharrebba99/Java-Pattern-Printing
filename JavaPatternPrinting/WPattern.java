import java.util.*;

class main{
    public static void main(String[] args){
      Scanner sc = new Scanner(System.in);
      int n=sc.nextInt();
      sc.close();
      if (n <= 0) {
          return;
      }

      System.out.println("* ".repeat(n * 2 - 1).trim());
      for (int i = 1; i < n; i++) {
          String indentation = " ".repeat(i);
          String wing = "* ".repeat(n - i);
          String gap = "  ".repeat(i - 1);
          System.out.println(indentation + wing + gap + wing.trim());
      }
    }
}
