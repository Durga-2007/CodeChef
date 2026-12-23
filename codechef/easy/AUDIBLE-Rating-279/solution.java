import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		for(int i=0;i<n;i++){
		    int x =sc.nextInt();
		    
		    if(x>=67 && x<=45000){
		        System.out.println("YES");
		    }else{
		        System.out.println("NO");
		    }
		}

	}
}
