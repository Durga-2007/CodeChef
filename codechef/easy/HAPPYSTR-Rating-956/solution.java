
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            String s = sc.next();

            int count = 0;
            boolean happy = false;

            int i = 0;

            while (i < s.length()) {

                char ch = s.charAt(i);

                if (ch == 'a' || ch == 'e' || ch == 'i' ||
                    ch == 'o' || ch == 'u') {

                    count++;

                    if (count > 2) {
                        happy = true;
                        break;
                    }
                }
                else {
                    count = 0;
                }

                i++;
            }
            if (happy) {
                System.out.println("Happy");
            }
            else {
                System.out.println("Sad");
            }
        }
    }
}
