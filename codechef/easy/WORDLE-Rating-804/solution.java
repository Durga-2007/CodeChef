import java.util.*;
import java.lang.*;
import java.io.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        for (int k = 0; k < t; k++) {
            String s = sc.next();
            String guess = sc.next();

            for (int i = 0; i < 5; i++) {
                if (s.charAt(i) == guess.charAt(i)) {
                    System.out.print("G");
                } else {
                    System.out.print("B");
                }
            }

            System.out.println();
        }
    }
}
