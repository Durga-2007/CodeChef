import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
	    Scanner sc = new Scanner(System.in);
		int T = sc.nextInt();
		
		for(int i=0;i<T;i++){
		    int n = sc.nextInt();
		    int[] arr = new int[n];
		    for(int j=0;j<n;j++){
		        arr[j] = sc.nextInt();
		    }
		    int largest=Integer.MIN_VALUE;
		    for(int k=0;k<n;k++){
		        if(arr[k]>largest){
		            largest = arr[k];
		        }
		    }
		    System.out.println(largest);
		}
		
	}
}
