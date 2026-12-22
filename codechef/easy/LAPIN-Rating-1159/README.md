# LAPIN - Rating 1159

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Lapindromes

 *Lapindrome* is defined as a string which when split in the middle, gives two halves having the same characters and same frequency of each character. If there are odd number of characters in the string, we ignore the middle character and check for lapindrome. For example ***gaga** *is a lapindrome, since the two halves ***ga*** and ***ga** *have the same characters with same frequency. Also, ***abccab***, ***rotor** *and ***xyzxy*** are a few examples of lapindromes. Note that ***abbaab** * is NOT a lapindrome. The two halves contain the same characters but their frequencies do not match. Your task is simple. Given a string, you need to tell if it is a lapindrome.

### Input:
First line of input contains a single integer **T**, the number of test cases. Each test is a single line containing a string **S** composed of only lowercase English alphabet.
### Output:
For each test case, output on a separate line: "YES" if the string is a lapindrome and "NO" if it is not.
### Constraints:
- 1 ≤ **T** ≤ 100
- 2 ≤ | **S** | ≤ 1000, where | **S** | denotes the length of **S** 
### Sample 1:
Input
Output
```
6
gaga
abcde
rotor
xyzxy
abbaab
ababc
```
```
YES
NO
YES
YES
NO
NO
```

## Solution

**Language:** Java  
**Runtime:** 0.13 s  
**Memory:** N/A  
**Submitted:** 2026-12-22T12:20:06.107Z  

```java
import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();

        for (int k = 0; k < t; k++) {
            String s = sc.next();

            int n = s.length();

            String left = s.substring(0, n / 2);
            String right = s.substring((n + 1) / 2);

            char[] a = left.toCharArray();
            char[] b = right.toCharArray();

            Arrays.sort(a);
            Arrays.sort(b);

            boolean flag = true;

            for (int i = 0; i < a.length; i++) {
                if (a[i] != b[i]) {
                    flag = false;
                    break;
                }
            }

            if (flag) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
	}
}

```

---

[View on CodeChef](https://www.codechef.com/problems/LAPIN)