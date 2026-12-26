import java.util.*;
import java.io.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashSet<Integer> set = new HashSet<>();
        for (int i = 0; i < 4; i++) {
            int a = sc.nextInt();
            set.add(a);
        }
        System.out.println(4 - set.size());
    }
}
