import java.util.*;
import java.io.*;

public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        String s = sc.next();
        String t = sc.next();

        String u = new StringBuilder(t).reverse().toString();

        if(s.equals(u)){
            System.out.println("YES");
        }else{
            System.out.println("NO");
        }
    }
}