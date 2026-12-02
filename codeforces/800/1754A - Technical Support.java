
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while(t-- > 0) {
            int n = sc.nextInt();
            String s = sc.next();

            Stack<Character> st = new Stack<>();

            for(char ch : s.toCharArray()) {

                if(ch == 'Q') {
                    st.push(ch);
                }
                else {
                    if(!st.isEmpty()) {
                        st.pop();
                    }
                }
            }

            System.out.println(st.isEmpty() ? "Yes" : "No");
        }
    }
}
