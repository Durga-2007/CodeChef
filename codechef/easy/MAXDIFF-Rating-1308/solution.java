import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		
		while(t-- >0){
		    int n = sc.nextInt();
		    int k = sc.nextInt();
		    
		    int[] a = new int[n];
		    for(int i=0;i<n;i++){
		        a[i]=sc.nextInt();
		    }
		    Arrays.sort(a);
		    
		    int sum = 0;
            for (int i = 0; i < n; i++) {
                sum += a[i];
            }

		    int son1 =0;
		    int son2 =0;
		    
		    for (int i = 0; i < k; i++) {
                son1 += a[i];
            }

            for (int i = 0; i < n - k; i++) {
                son2 += a[i];
            }

            int ans1 = sum - 2 * son1;
            int ans2 = sum - 2 * son2;

            System.out.println(Math.max(ans1, ans2));
		}

	}
}
