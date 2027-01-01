# LJAAS59 - Rating 650

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Positive and Negative

Write a program to check whether the three given numbers as input are **Positive, Negative, or Zero**.

### Sample 1:
Input
Output
```
20  
0  
-95
```
```
Positive  
Zero  
Negative
```

## Solution

**Language:** Java  
**Runtime:** 0.08 s  
**Memory:** N/A  
**Submitted:** 2027-01-01T10:35:52.483Z  

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int num;

        num = scanner.nextInt();

        if (num > 0) {
            System.out.println("Positive");
        }
        else if (num == 0) {
            System.out.println("Zero");
        }
        else {
            System.out.println("Negative");
        }

        num = scanner.nextInt();

        if (num > 0) {
            System.out.println("Positive");
        }
        else if (num == 0) {
            System.out.println("Zero");
        }
        else {
            System.out.println("Negative");
        }

        num = scanner.nextInt();

        if (num > 0) {
            System.out.println("Positive");
        }
        else if (num == 0) {
            System.out.println("Zero");
        }
        else {
            System.out.println("Negative");
        }
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/LJAAS59)