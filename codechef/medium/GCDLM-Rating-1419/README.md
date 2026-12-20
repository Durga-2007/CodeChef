# GCDLM - Rating 1419

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### GCD and LCM

Alice and Bob are playing a game. They have two positive integers $X$ and $Y$.

In one operation:

- First Alice would replace **exactly one** of the numbers with the gcd of current numbers. In words, she would select either $X$ or $Y$ and replace it with $\gcd(X,Y)$.
- Then Bob would replace **exactly one** of the numbers with the lcm of current numbers.

Find the **minimum sum** of numbers they can achieve after $K$ number of operations.

### Input Format
- The first line of input will contain a single integer $T$, denoting the number of test cases.
- Each test case consists of three space-separated integers $X, Y,$ and $K$ — denoting the initial numbers and the number of operations.
### Output Format

For each test case, output on a new line, the **minimum sum** of numbers they can achieve after $K$ operations.

### Constraints
- $1 \leq T \leq 10^5$
- $1 \leq X, Y, K \leq 10^5$
### Sample 1:
Input
Output
```
3
4 2 1
1 5 2
4 4 10

```
```
4
2
8

```
### Explanation:

 **Test case $1$:** Alice will replace $4$ by the gcd, which is $2$. The numbers become $2$ and $2$. Then, Bob will replace $2$ with the lcm, which is $2$. Thus, the final sum is $4$.

 **Test case $3$:** Since both numbers are equal, both gcd and lcm would be $4$. Thus, the sum of two numbers after all operations remains same, i.e., $8$.

## Solution

**Language:** Java  
**Runtime:** 1.12 s  
**Memory:** N/A  
**Submitted:** 2026-12-20T06:48:03.640Z  

```java
import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();

        int[] x = new int[T];
        int[] y = new int[T];
        int[] k = new int[T];

        for(int i=0; i<T; i++){
            x[i] = sc.nextInt();
            y[i] = sc.nextInt();
            k[i] = sc.nextInt();
        }

        for(int i=0; i<T; i++){

            int a = x[i];
            int b = y[i];

            while(b != 0){
                int temp = b;
                b = a % b;
                a = temp;
            }

            int gcd = a;

            if(k[i] == 1){
                System.out.println(Math.min(x[i],y[i]) + gcd);
            }
            else{
                System.out.println(2 * gcd);
            }
        }

	}
}

```

---

[View on CodeChef](https://www.codechef.com/problems/GCDLM)