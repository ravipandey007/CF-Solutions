import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int k = sc.nextInt();    // cost of first banana
      int n = sc.nextInt();      // init no. doller soldier have
      int w = sc.nextInt();      // no. of banana soldier wants

      int cost = 0; 
      for(int i = 1; i <= w; i++){
        cost += k * i; 
      }
      System.out.println(Math.max(0, cost - n));
    }
}
