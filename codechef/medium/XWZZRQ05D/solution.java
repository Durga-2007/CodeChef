
import java.util.ArrayList;
import java.util.Scanner;

class Codechef {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Step 1: Get size
        int n = sc.nextInt();

        // Step 2: Create ArrayList
        ArrayList<Integer> l = new ArrayList<>();

        // Step 3: Get n numbers
        for (int i = 0; i < n; i++) {
            l.add(sc.nextInt());
        }

        // Step 4: Update even elements
        for (int i = 0; i < n; i++) {
            if (l.get(i) % 2 == 0) {
                l.set(i, l.get(i) + 1);
            }
        }

        // Step 5: Print updated array
        System.out.println("Updated Array:");

        for (int i = 0; i < n; i++) {
            System.out.println(l.get(i));
        }

        sc.close();
    }
}
