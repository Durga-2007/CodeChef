
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            String s = sc.next();

            int balance = 0;
            int ans = 0;

            for (int i = 0; i < s.length(); i++) {

                if (s.charAt(i) == '<') {
                    balance++;
                } else {
                    balance--;
                }

                if (balance < 0) {
                    break;
                }

                if (balance == 0) {
                    ans = i + 1;
                }
            }

            System.out.println(ans);
        }
    }
}
