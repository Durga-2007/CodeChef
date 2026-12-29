# XWZZRQ05D

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Modify Even Elements

You are required to read a list of numbers from the user, check each one, and apply a specific update based on whether the number is even or odd.

 **Tasks** :

- Take an integer `n` as input — this represents the **size of the ArrayList**.
- Take input of `n` integers from the user and store them in an ArratList.
- For each element in the ArrayList:
- If the element is **even**, update it by adding `1`.
- If the element is **odd**, leave it unchanged.
- Print the **entire updated array**.
### Sample 1:
Input
Output
```
5
10 3 4 7 8
```
```
Updated Array:
11
3
5
7
9
```

## Solution

**Language:** Java  
**Runtime:** 0.08 s  
**Memory:** N/A  
**Submitted:** 2026-12-29T13:55:51.623Z  

```java

import java.util.ArrayList;
import java.util.Scanner;

class Codechef {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Step 1: Get size
        int n = sc.nextInt();

        // Step 2: Create ArrayList
        ArrayList<Integer> l = new ArrayList<>();

        // Step 3: Get n numbers
        for (int i = 0; i < n; i++) {
            l.add(sc.nextInt());
        }

        // Step 4: Update even elements
        for (int i = 0; i < n; i++) {
            if (l.get(i) % 2 == 0) {
                l.set(i, l.get(i) + 1);
            }
        }

        // Step 5: Print updated array
        System.out.println("Updated Array:");

        for (int i = 0; i < n; i++) {
            System.out.println(l.get(i));
        }

        sc.close();
    }
}

```

---

[View on CodeChef](https://www.codechef.com/problems/XWZZRQ05D)