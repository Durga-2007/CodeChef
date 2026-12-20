# PRB01 - Rating 850

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Primality Test

Alice and Bob are meeting after a long time. As usual they love to play some math games. This times Alice takes the call and decides the game. The game is very simple, Alice says out an integer and Bob has to say whether the number is prime or not. Bob as usual knows the logic but since Alice doesn't give Bob much time to think, so Bob decides to write a computer program.

Help Bob accomplish this task by writing a computer program which will calculate whether the number is prime or not.

Note that 1 is not a prime number.

### Input

The first line of the input contains an integer T, the number of testcases. T lines follow.

Each of the next T lines contains an integer N which has to be tested for primality.

### Output

For each test case output in a separate line, "yes" if the number is prime else "no."

### Constraints
- 1 **≤** **T** **≤** 20
- 1 **≤** **N** **≤** 100000
### Sample 1:
Input
Output
```
5
23
13
20
1000
99991
```
```
yes
yes
no
no
yes
```

## Solution

**Language:** Java  
**Runtime:** 0.09 s  
**Memory:** N/A  
**Submitted:** 2026-12-20T06:02:52.799Z  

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
		int[] a = new int[T];
		
		for(int i=0;i<T;i++){
		    a[i] = sc.nextInt();
		}
		
		for(int j=0;j<T;j++){
		    int count =0;
		    for(int k=1;k<=a[j];k++){
		        if(a[j]%k==0){
		            count++;
		        }
		    }
		    if(count==2){
		        System.out.println("yes");
		    }
		    else{
		        System.out.println("no");
		    }
		}

	}
}

```

---

[View on CodeChef](https://www.codechef.com/problems/PRB01)