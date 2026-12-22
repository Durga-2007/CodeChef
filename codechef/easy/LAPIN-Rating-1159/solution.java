import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();

        for (int k = 0; k < t; k++) {
            String s = sc.next();

            int n = s.length();

            String left = s.substring(0, n / 2);
            String right = s.substring((n + 1) / 2);

            char[] a = left.toCharArray();
            char[] b = right.toCharArray();

            Arrays.sort(a);
            Arrays.sort(b);

            boolean flag = true;

            for (int i = 0; i < a.length; i++) {
                if (a[i] != b[i]) {
                    flag = false;
                    break;
                }
            }

            if (flag) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
	}
}
