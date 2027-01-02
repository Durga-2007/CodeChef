# LJAAS110 - Rating 750

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Print factorial

Write a program that uses a do-while loop to find the factorial of a given input number.

### Sample 1:
Input
Output
```
5
```
```
120
```
### Explanation:

1 x 2 x 3 x 4 x 5 = 120

### Sample 2:
Input
Output
```
6
```
```
720
```
### Explanation:

1 x 2 x 3 x 4 x 5 x 6 = 720

## Solution

**Language:** Java  
**Runtime:** 0.07 s  
**Memory:** N/A  
**Submitted:** 2027-01-02T03:25:00.245Z  

```java
import java.util.Scanner;

class Codechef
{
	public static void main (String[] args)
	{
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int fac = 1;
		for(int i=1;i<=n;i++){
		    fac *= i;
		}
		System.out.println(fac);

	}
}

```

---

[View on CodeChef](https://www.codechef.com/problems/LJAAS110)