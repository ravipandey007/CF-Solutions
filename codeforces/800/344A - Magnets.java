import java.io.*;
import java.util.*;

public class Main {
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int count = 1;
    char last = ' ';
    for(int i = 0; i < n; i++){
        String t = sc.next();
        
        if(t.charAt(0) == last){
            count++;
        }
        last = t.charAt(1);
    }
    System.out.println(count);
  }
}
/* The problem is speed. Java strings are immutable,
 so s += t copies the whole string on every iteration,
  which makes the loop O(n²). With n up to 100,000, that's
   billions of character copies and risks a Time Limit Exceeded.
   previously i am concatinating the string and this makes a looop */