# DPFIBONACCI - Rating 1050

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Fibonacci Series

Given an integer $N$, output the $N^{th}$ term in the Fibonacci Series. The Fibonacci Series is: `0 1 1 2 3 5 8...`

Complete the function `fib()` function to solve this problem using **recursion**.

### Input Format
- The input contains a single integer $N$.
### Output Format

Output the $N^{th}$ term in the Fibonacci Series.

### Constraints
- $1 \leq N \leq 100$
### Sample 1:
Input
Output
```
1
```
```
0
```
### Sample 2:
Input
Output
```
2
```
```
1
```
### Sample 3:
Input
Output
```
7
```
```
8
```

## Solution

**Language:** Java  
**Runtime:** 0.12 s  
**Memory:** N/A  
**Submitted:** 2026-12-23T15:09:20.697Z  

```java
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
```

---

[View on CodeChef](https://www.codechef.com/problems/DPFIBONACCI)