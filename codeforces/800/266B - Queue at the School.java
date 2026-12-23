import java.util.*;
import java.io.*;

public class Main{
    public static String solve(String s){
        char[] chars = s.toCharArray(); 
        for(int i = 1; i < s.length(); i++){
            if(chars[i] == 'G' && chars[i-1] == 'B'){
            char temp = chars[i];
            chars[i] = chars[i-1];
            chars[i-1] = temp;
            i++; //skip
            }
        }
        return new String(chars);
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int n = sc.nextInt();
        String s = sc.next();

        for(int i = 0; i < n; i++){
            s = solve(s);
        }

        System.out.println(s);
        sc.close();
    }
}