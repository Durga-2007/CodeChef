# LJAAS30 - Rating 650

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Convert Temperature

Declare a variable **"temperature"** and initialise it with a value of **25.5** (in Celsius) and Print it in Celsius and Kelvin(add 273 to temperature in Celsius). Print the output in the same format as given below.(there is a single space around - (hyphen))

### Sample 1:
Input
Output
```
```
```
Celsius - 25.5  
Kelvin - 298.5  
```

## Solution

**Language:** Java  
**Runtime:** 0.05 s  
**Memory:** N/A  
**Submitted:** 2026-12-30T16:03:42.210Z  

```java
public class Main {
    public static void main(String[] args) {

        double temperature = 25.5;
        double kelvin = temperature + 273;

        System.out.println("Celsius - " + temperature);
        System.out.println("Kelvin - " + kelvin);
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/LJAAS30)