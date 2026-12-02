
import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while(t-- > 0) {
            int n = sc.nextInt();
            String s = sc.next();

            int available = 0;
            boolean valid = true;

            for(int i = n - 1; i >= 0; i--) {

                if(s.charAt(i) == 'A') {
                    available++;
                }
                else {
                    if(available > 0) {
                        available--;
                    }
                    else {
                        valid = false;
                        break;
                    }
                }
            }

            System.out.println(valid ? "Yes" : "No");
        }
    }
}
