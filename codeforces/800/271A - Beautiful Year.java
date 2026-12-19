import java.util.*;
import java.io.*;

public class Main{
    public static int solve(int nums){
        HashSet<Integer> set = new HashSet<>();
        int n = nums;

        while(n > 0){
            int x = n % 10;

            if(set.contains(x)){
                return solve(nums + 1);
            }else{
                set.add(x);
                n /= 10;
            }
        }
        return nums;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        System.out.println(solve(n+1));
    }
}