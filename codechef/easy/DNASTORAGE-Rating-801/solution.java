import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();

        while (t-- > 0) {
            int n = scanner.nextInt();
            String s = scanner.next();

            for (int i = 0; i < n; i += 2) {
                String pair = s.substring(i, i + 2);

                if (pair.equals("00")) {
                    System.out.print("A");
                }
                else if (pair.equals("01")) {
                    System.out.print("T");
                }
                else if (pair.equals("10")) {
                    System.out.print("C");
                }
                else {
                    System.out.print("G");
                }
            }
            System.out.println();
        }
    }
}
