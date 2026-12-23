# FCTRL2 - Rating 420

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Small factorials

You are asked to calculate factorials of some small positive integers.

### Input

An integer t, 1<=t<=100, denoting the number of testcases, followed by t lines, each containing a single integer n, 1 <= n <= 100

### Output

For each integer n given at input, display a line with the value of n!

 **Note:** For larger numbers, their factorial can overflows any available numeric data type in C.

### Sample 1:
Input
Output
```
4
1
2
5
3
```
```
1
2
120
6
```

## Solution

**Language:** Java  
**Runtime:** 0.11 s  
**Memory:** N/A  
**Submitted:** 2026-12-23T16:21:58.063Z  

```java
import java.util.*;
import java.lang.*;
import java.io.*;
import java.math.BigInteger;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
    
        for(int i=0; i<T; i++){
            int n = sc.nextInt();
            BigInteger fac = BigInteger.ONE;

            for(int k=1; k<=n; k++){
                fac = fac.multiply(BigInteger.valueOf(k));
            }

            System.out.println(fac);
        }

	}
}

```

---

[View on CodeChef](https://www.codechef.com/problems/FCTRL2)