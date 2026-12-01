import java.util.*;
import java.io.*;
public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String s = sc.next();

		int countUpper = 0;
		int countLower = 0;

		for(int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			if(Character.isLowerCase(ch)) {
				countLower++;
			} else {
				countUpper++;
			}
		}

		if(countLower >= countUpper) {
			s = s.toLowerCase();
		} else {
			s = s.toUpperCase();
		}
        System.out.print(s);
	}
}