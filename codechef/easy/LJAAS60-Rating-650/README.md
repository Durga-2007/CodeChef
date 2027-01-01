# LJAAS60 - Rating 650

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Grades of Student

Write a program to print the grades of 3 students based on the marks they have obtained provided as input. The student is graded **A** if marks are greater than **90**, **B** if marks are greater than **70**, **C** if greater than or equal to **40**, else **F**.

[ **Note:** You need to take inputs for all 3 students.]

### Sample 1:
Input
Output
```
95  
40  
20  
```
```
A  
C  
F  
```

## Solution

**Language:** Java  
**Runtime:** 0.08 s  
**Memory:** N/A  
**Submitted:** 2027-01-01T10:40:01.164Z  

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int marks;

        marks = sc.nextInt();

        if (marks > 90) {
            System.out.println("A");
        }
        else if (marks > 70) {
            System.out.println("B");
        }
        else if (marks >= 40) {
            System.out.println("C");
        }
        else {
            System.out.println("F");
        }

        marks = sc.nextInt();

        if (marks > 90) {
            System.out.println("A");
        }
        else if (marks > 70) {
            System.out.println("B");
        }
        else if (marks >= 40) {
            System.out.println("C");
        }
        else {
            System.out.println("F");
        }

        marks = sc.nextInt();

        if (marks > 90) {
            System.out.println("A");
        }
        else if (marks > 70) {
            System.out.println("B");
        }
        else if (marks >= 40) {
            System.out.println("C");
        }
        else {
            System.out.println("F");
        }
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/LJAAS60)