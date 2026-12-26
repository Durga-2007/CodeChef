# COMPILER - Rating 1588

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Compilers and Parsers
### Longest Valid Prefix

You are given a string $S$ consisting only of the characters `<` and `>`.

An expression is considered valid if:

- Every `<` character has a corresponding `>` character appearing after it.
- Every `>` character has a corresponding `<` character appearing before it.
- Each character belongs to exactly one matching pair.

For example, the following expressions are valid:

```
<>
<<>>
<><>

```

The following expressions are invalid:

```
>>
><><
<<>

```

Your task is to find the length of the longest valid prefix of $S$.

A prefix is a contiguous sequence of characters starting from the beginning of the string.

If no non-empty valid prefix exists, output $0$.

### Input Format
- The first line contains an integer $T$, denoting the number of test cases.
- Each test case consists of a single line containing the string $S$.
### Output Format

For each test case, print a single integer representing the length of the longest valid prefix of $S$. Print $0$ if no non-empty valid prefix exists.

### Constraints
- $1 \leq T \leq 100$
- $1 \leq |S| \leq 10^5$
- $S$ contains only `<` and `>` characters.
- The sum of $|S|$ over all test cases does not exceed $10^6$.
### Sample 1:
Input
Output
```
3
<<>>
><
<>>>
```
```
4
0
2
```

## Solution

**Language:** Java  
**Runtime:** 0.40 s  
**Memory:** N/A  
**Submitted:** 2026-12-26T16:15:44.021Z  

```java

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            String s = sc.next();

            int balance = 0;
            int ans = 0;

            for (int i = 0; i < s.length(); i++) {

                if (s.charAt(i) == '<') {
                    balance++;
                } else {
                    balance--;
                }

                if (balance < 0) {
                    break;
                }

                if (balance == 0) {
                    ans = i + 1;
                }
            }

            System.out.println(ans);
        }
    }
}

```

---

[View on CodeChef](https://www.codechef.com/problems/COMPILER)