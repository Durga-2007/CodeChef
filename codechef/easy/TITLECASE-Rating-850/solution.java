import java.util.*;
import java.lang.*;
import java.io.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();
        sc.nextLine();

        for (int k = 0; k < t; k++) {
            String s = sc.nextLine();
            String[] words = s.split(" ");

            for (int i = 0; i < words.length; i++) {

                if (words[i].equals(words[i].toUpperCase())) {
                    System.out.print(words[i]);
                } 
                else {
                    System.out.print(
                        words[i].substring(0, 1).toUpperCase() +
                        words[i].substring(1).toLowerCase()
                    );
                }

                if (i < words.length - 1) {
                    System.out.print(" ");
                }
            }

            System.out.println();
        }
    }
}
