import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef {
    public static void main(String[] args) throws java.lang.Exception {

        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while(t-- > 0) {

            String s = sc.next();
            int count = 0;

            for(int i = 0; i < s.length(); i++) {

                if(s.charAt(i) == '(') {
                    count++;
                }
                else {
                    count--;
                }

                if(count < 0) {
                    break;
                }
            }

            if(count == 0) {
                System.out.println(1);
            }
            else {
                System.out.println(0);
            }
        }
    }
}