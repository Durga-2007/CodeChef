import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
    static HashMap<Long, Long> dp = new HashMap<>();
    static long solve(long n)
    {
        if(n == 0)
        {
            return 0;
        }
        if(dp.containsKey(n))
        {
            return dp.get(n);
        }
        long exchange = solve(n/2) + solve(n/3) + solve(n/4);
        long ans = Math.max(n, exchange);
        dp.put(n, ans);
        return ans;
    }

    public static void main (String[] args) throws java.lang.Exception
    {
        Scanner sc = new Scanner(System.in);
        while(sc.hasNextLong())
        {
            long n = sc.nextLong();

            System.out.println(solve(n));
        }
    }
}
