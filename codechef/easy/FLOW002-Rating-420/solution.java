import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
	    Scanner sc = new Scanner(System.in);
	    int n = sc.nextInt();
	    int[] a = new int[n];
	    
	    for(int i=0;i<n;i++){
	        
	        int A = sc.nextInt();
            int B = sc.nextInt();

            int rem = A % B;

            System.out.println(rem);
	    }

	}
}
