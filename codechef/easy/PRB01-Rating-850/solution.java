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
		    int count =0;
		    for(int k=1;k<=a[j];k++){
		        if(a[j]%k==0){
		            count++;
		        }
		    }
		    if(count==2){
		        System.out.println("yes");
		    }
		    else{
		        System.out.println("no");
		    }
		}

	}
}
