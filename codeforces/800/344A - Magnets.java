import java.io.*;

public class Main {
  public static void main(String[] args) throws IOException {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    int n = Integer.parseInt(br.readLine().trim());
    String prev = "";
    int count = 0;

    for (int i = 0; i < n; i++) {
      String t = br.readLine().trim();
      if (!t.equals(prev)) {
        count++;
        prev = t;
      }
    }

    System.out.println(count);
  }
}
/* The problem is speed. Java strings are immutable,
 so s += t copies the whole string on every iteration,
  which makes the loop O(n²). With n up to 100,000, that's
   billions of character copies and risks a Time Limit Exceeded.
   previously i am concatinating the string and this makes a looop */