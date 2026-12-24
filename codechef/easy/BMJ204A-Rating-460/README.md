# BMJ204A - Rating 460

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Practice problem - Squats

Some more practice problems for you to do yourself.

You decided to do $X$ sets of squats at the gym today. Each set consists of $15$ squats. Determine the total number of squats that you did today.

### Input Format
- The first line contains a single integer $T$ — the number of test cases. Then the test cases follow.
- The first and only line of each test case contains an integer $X$ — the total number of sets of squats that you did.
### Output Format

For each test case, output the total number of squats done.

### Sample 1:
Input
Output
```
3
1
4
99

```
```
15
60
1485

```

## Solution

**Language:** Java  
**Runtime:** 0.19 s  
**Memory:** N/A  
**Submitted:** 2026-12-24T16:39:42.946Z  

```java
import java.util.Scanner;

class Codechef
{
	public static void main (String[] args)
	{
		Scanner read = new Scanner(System.in);
		
		int t = read.nextInt();
		for(int i=0; i<t; i++)
		
		{
		    int n = read.nextInt();
		    int val = n * 15;
		    System.out.println(val);
		}
	}
}
```

---

[View on CodeChef](https://www.codechef.com/problems/BMJ204A)