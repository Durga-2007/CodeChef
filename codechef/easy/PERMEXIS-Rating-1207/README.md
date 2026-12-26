# PERMEXIS - Rating 1207

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Watson asks Does Permutation Exist

Watson gives an array **A** of **N** integers **A1, A2,..., AN** to Sherlock. He wants Sherlock to reorganize the array in a way such that no two adjacent numbers differ by more than 1.

Formally, if reorganized array is **B1, B2,..., BN**, then the condition that **| Bi - Bi + 1 | ≤ 1**, for all **1 ≤ i < N** (where **|x|** denotes the absolute value of **x**) should be met.

Sherlock is not sure that a solution exists, so he asks you.

### Input

First line contains **T**, number of test cases. Each test case consists of **N** in one line followed by **N** integers in next line denoting **A1, A2,..., AN**.

### Output

For each test case, output in one line **YES** or **NO** denoting if array **A** can be reorganized in required way or not.

### Constraints
- **1** ≤  **T** ≤  **100** 
- **1** ≤  **N** ≤  **105** 
- **1** ≤  **Ai** ≤  **109** 
- Sum of **N** over all test cases ≤ **2*105** 
### Sample 1:
Input
Output
```
2
4
3 2 2 3 
2
1 5
```
```
YES
NO
```
### Explanation:

Test case 1: No need to reorganise. Test case 2: No possible way.

## Solution

**Language:** Java  
**Runtime:** 0.57 s  
**Memory:** N/A  
**Submitted:** 2026-12-26T16:45:00.673Z  

```java
import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
	    Scanner sc = new Scanner(System.in);
	    int t =sc.nextInt();
	    
	    while(t-- >0){
	        int n =sc.nextInt();
	        int a[] = new int[n];
	        
	        for(int i=0;i<n;i++){
	            a[i] = sc.nextInt();
	        }
	        Arrays.sort(a);
	        boolean value = true;
	        
	        for(int i=0;i<n - 1;i++){
	            if(Math.abs(a[i] - a[i+1]) > 1){
	                value = false;
	                break;
	            }
	        }
	        if(value){
	            System.out.println("YES");
	        }
	        else{
	            System.out.println("NO");
	        }
	    }

	}
}

```

---

[View on CodeChef](https://www.codechef.com/problems/PERMEXIS)