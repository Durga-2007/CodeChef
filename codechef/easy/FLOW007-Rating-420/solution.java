import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc = new Scanner(System.in);
		int T = sc.nextInt();
		int[] a = new int[T];
		
		for(int i=0;i<T;i++){
		    a[i] = sc.nextInt();
		}
		for(int j=0;j<T;j++){
		    int rev =0;
		    while(a[j]>0){
		        int val = a[j]%10;
		        rev = rev*10 + val;
		        a[j] = a[j]/10;
		    }
		    System.out.println(rev);
		}

	}
}
