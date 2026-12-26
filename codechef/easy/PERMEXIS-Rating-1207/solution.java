import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
	    Scanner sc = new Scanner(System.in);
	    int t =sc.nextInt();
	    
	    while(t-- >0){
	        int n =sc.nextInt();
	        int a[] = new int[n];
	        
	        for(int i=0;i<n;i++){
	            a[i] = sc.nextInt();
	        }
	        Arrays.sort(a);
	        boolean value = true;
	        
	        for(int i=0;i<n - 1;i++){
	            if(Math.abs(a[i] - a[i+1]) > 1){
	                value = false;
	                break;
	            }
	        }
	        if(value){
	            System.out.println("YES");
	        }
	        else{
	            System.out.println("NO");
	        }
	    }

	}
}
