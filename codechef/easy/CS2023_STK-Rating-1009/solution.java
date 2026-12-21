
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            
            int n = sc.nextInt();
            int[] a = new int[n];
            int[] b = new int[n];

            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }

            for (int i = 0; i < n; i++) {
                b[i] = sc.nextInt();
            }

            int om = 0;
            int addy = 0;

            int count1 = 0;
            int count2 = 0;

            for (int i = 0; i < n; i++) {

                if (a[i] > 0) {
                    count1++;

                    if (count1 > om) {
                        om = count1;
                    }
                } else {
                    count1 = 0;
                }
            }

            for (int i = 0; i < n; i++) {

                if (b[i] > 0) {
                    count2++;

                    if (count2 > addy) {
                        addy = count2;
                    }
                } else {
                    count2 = 0;
                }
            }

            if (om > addy) {
                System.out.println("OM");
            } else if (addy > om) {
                System.out.println("ADDY");
            } else {
                System.out.println("DRAW");
            }
        }
    }
}
