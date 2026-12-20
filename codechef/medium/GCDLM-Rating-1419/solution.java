import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();

        int[] x = new int[T];
        int[] y = new int[T];
        int[] k = new int[T];

        for(int i=0; i<T; i++){
            x[i] = sc.nextInt();
            y[i] = sc.nextInt();
            k[i] = sc.nextInt();
        }

        for(int i=0; i<T; i++){

            int a = x[i];
            int b = y[i];

            while(b != 0){
                int temp = b;
                b = a % b;
                a = temp;
            }

            int gcd = a;

            if(k[i] == 1){
                System.out.println(Math.min(x[i],y[i]) + gcd);
            }
            else{
                System.out.println(2 * gcd);
            }
        }

	}
}
