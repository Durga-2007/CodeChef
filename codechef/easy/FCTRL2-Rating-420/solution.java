import java.util.*;
import java.lang.*;
import java.io.*;
import java.math.BigInteger;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
    
        for(int i=0; i<T; i++){
            int n = sc.nextInt();
            BigInteger fac = BigInteger.ONE;

            for(int k=1; k<=n; k++){
                fac = fac.multiply(BigInteger.valueOf(k));
            }

            System.out.println(fac);
        }

	}
}
