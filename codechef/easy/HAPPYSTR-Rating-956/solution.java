import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();

        while (t-- > 0) {
            String s = scanner.next();

            int count = 0;
            boolean flag = false;

            for (int i = 0; i < s.length(); i++) {

                char ch = s.charAt(i);

                if (ch == 'a' || ch == 'e' || ch == 'i' ||
                    ch == 'o' || ch == 'u') {

                    count++;

                    if (count > 2) {
                        flag = true;
                        break;
                    }

                } else {
                    count = 0;
                }
            }

            if (flag) {
                System.out.println("HAPPY");
            } else {
                System.out.println("SAD");
            }
        }
    }
}
