import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
	    Scanner sc = new Scanner(System.in);
	    int T = sc.nextInt();
	    int[] arr = new int[T];
	    for(int i=0;i<T;i++){
	        arr[i] = sc.nextInt();
	    }
	    
	    for(int j=0;j<T;j++){
	        int sum = 0;
	        while(arr[j]>0){
	            int val = arr[j]%10;
	            sum += val;
	            arr[j] = arr[j]/10;
	            
	        }
	        System.out.println(sum);
	    }
	    

	}
}
