import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            String s = sc.next();

            int i = s.length() - 1;

            while (i >= 0 && s.charAt(i) == '9') {
                i--;
            }

            if (i == -1) {
                s = "1" + "0".repeat(s.length());
            } else {
                char[] a = s.toCharArray();
                a[i]++;

                i++;

                while (i < a.length) {
                    a[i] = '0';
                    i++;
                }

                s = new String(a);
            }

            System.out.println(s);
        }

	}
}
