import java.util.*;
import java.io.*;
public class Main{

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        StringBuilder sb = new StringBuilder();
        String s1 = "I hate it";
        String s2 = "I hate that";
        String s3 = "I love it";
        String s4 = "I love that";
        for(int i = 0; i < n; i++){
            if(i == n-1){
                if(i % 2 == 0){
                    sb.append(s1);
                }else{
                    sb.append(s3);
                }
            }else{
                    if(i % 2 == 0){
                        sb.append(s2);
                    }else{
                        sb.append(s4);
                    }
            }
            sb.append(" ");
        }
        System.out.println(sb);
    }
}
