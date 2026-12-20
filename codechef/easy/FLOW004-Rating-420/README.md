# FLOW004 - Rating 420

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### First and Last Digit

Given an integer **N** . Write a program to obtain the sum of the first and last digits of this number.

### Input Format

The first line contains an integer **T**, the total number of test cases. Then follow **T** lines, each line contains an integer **N**.

### Output Format

For each test case, display the sum of first and last digits of **N** in a new line.

### Constraints
- $1 \leq T \leq 1000$
- $1 \leq N \leq 1000000$
### Sample 1:
Input
Output
```
3 
1234
124894
242323

```
```
5
5
5
```

## Solution

**Language:** Java  
**Runtime:** 0.13 s  
**Memory:** N/A  
**Submitted:** 2026-12-20T05:47:24.972Z  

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
		int[] arr = new int[T];
		
		for(int i=0;i<T;i++){
		    arr[i] = sc.nextInt();
		}
		for(int j=0;j<T;j++){
		    
		    int last = arr[j]%10;
		    while(arr[j]>=10){
		        arr[j] = arr[j]/10;
		    }
		    int first = arr[j]; 
		    int sum = first+last;
		    System.out.println(sum);
		    
		}

	}
}

```

---

[View on CodeChef](https://www.codechef.com/problems/FLOW004)