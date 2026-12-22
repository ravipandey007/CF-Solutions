import java.util.*;
import java.io.*;

public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int ans = 0;
        int res = Integer.MIN_VALUE;
        for(int i = 0; i < n; i++){
            int x = sc.nextInt();
            int y = sc.nextInt();

            ans -= x;
            ans += y;

            res = Math.max(res, ans);
        }

        System.out.println(res);
    }
}