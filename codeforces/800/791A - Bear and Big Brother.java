import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
      int a = sc.nextInt();
      int b = sc.nextInt();
      int count = 0;
      
      if(a == b){
        System.out.println("1");
      }else{
        while(a <= b){
          a *= 3;
          b *= 2;
          count++;
        }
        System.out.println(count);
      }
    }
}
