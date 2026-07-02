import java.util.*;

public class prirme {
  public static void main(String args[]) {
    Scanner sc = new Scanner(System.in);

    int n = sc.nextInt();
    if (n == 2) {
      System.out.println("Prime");
    }
    boolean x = true;
    for (int i = 2; i <= n - 1; i++) {
      if (n % i == 0) {
        System.out.println("NOt a Prime");
        x = false;
        break;
      }

    }

    if (x == true) {
      System.out.println("is Prime");
    } else {
      System.out.println("");
    }

  }
}
