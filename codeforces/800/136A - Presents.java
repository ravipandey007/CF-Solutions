import java.util.*;
import java.io.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] res = new int[n];
        Arrays.fill(res, -1);
        int[] opr = new int[n];
        for (int i = 0; i < n; i++) {
           opr[i] =  sc.nextInt();
        }

        for(int i = 0; i < n; i++){
            res[opr[i] - 1] = i+1;
        }

        for (int i = 0; i < n; i++) {
            System.out.print(res[i] + " ");
        }
    }
}
