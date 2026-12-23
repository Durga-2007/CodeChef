import java.util.Scanner;
import java.math.BigInteger;

public class Main {

    static BigInteger[] dp = new BigInteger[101];

    static BigInteger fib(int n) {

        if (n == 1) {
            return BigInteger.ZERO;
        }

        if (n == 2) {
            return BigInteger.ONE;
        }

        if (dp[n] != null) {
            return dp[n];
        }

        dp[n] = fib(n - 1).add(fib(n - 2));

        return dp[n];
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        System.out.println(fib(n));
    }
}