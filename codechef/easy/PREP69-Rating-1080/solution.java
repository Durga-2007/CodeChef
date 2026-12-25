import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		
		while(t-- > 0){
		    int n = sc.nextInt();
		    int[] arr = new int[n];
		    for(int i=0;i<n;i++){
		        arr[i] = sc.nextInt();
		    }
		    Set<Integer> s = new LinkedHashSet<>();
		    
		    for(int i=0;i<n;i++){
		        s.add(arr[i]);
		    }
		    System.out.println(s.size());
		    for (int x : s){
		        System.out.print(x+" ");
		    }
		    System.out.println();
		    
		}

	}
}
