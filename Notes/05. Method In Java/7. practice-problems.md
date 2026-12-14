# **10. Methods – Practice Problems**

These questions are designed to practice Method Overloading, Stack and Stack Frames, Recursion, and Recursive Dry Runs.

## **10.1 Beginner Level**

**Q1. Print Numbers Using Recursion**

Write a recursive method to print numbers from 1 to 10.

Expected Output:

```text
1
2
3
4
5
6
7
8
9
10
```

**Q2. Print Numbers in Reverse**

Write a recursive method to print numbers from 10 to 1.

Expected Output:

```text
10
9
8
7
6
5
4
3
2
1
```

**Q3. Calculate Factorial**

Write a recursive method to calculate the factorial of a number.

Example:

```text
Input: 5
Output: 120
```

**Q4. Calculate Sum of Natural Numbers**

Write a recursive method to calculate the sum of the first N natural numbers.

Example:

```text
Input: 5

Output: 15

Explanation:
5 + 4 + 3 + 2 + 1 = 15
```

**Q5. Understand Base Condition**

Write a recursive method to print numbers from N to 1.

Identify:
- Base Condition
- Recursive Condition

## **10.2 Intermediate Level**

**Q6. Calculate Power of a Number**

Write a recursive method to calculate the power of a number.

Example:

```text
Input:
Base = 2
Power = 3

Output: 8

Explanation:
2 × 2 × 2 = 8
```

**Q7. Count Digits Using Recursion**

Write a recursive method to count the number of digits in a given number.

Example:

```text
Input: 12345
Output: 5
```

**Q8. Reverse a Number Using Recursion**

Write a recursive method to reverse a number.

Example:

```text
Input: 1234
Output: 4321
```

**Q9. Calculate Sum of Digits**

Write a recursive method to calculate the sum of digits of a number.

Example:

```text
Input: 1234

Output: 10

Explanation:
1 + 2 + 3 + 4 = 10
```

**Q10. Fibonacci Series Using Recursion**

Write a recursive method to calculate the Fibonacci number at a given position.

Example:

```text
Input: 6
Output: 8
```

Assume the sequence starts with `0, 1, 1, 2, 3, 5, 8...` and position numbering starts from 0.

## **10.3 Advanced Level**

**Q11. Check Palindrome Using Recursion**

Write a recursive method to check whether a given number is a palindrome.

Example:

```text
Input: 121
Output: Palindrome
```

**Q12. Find GCD Using Recursion**

Write a recursive method to find the Greatest Common Divisor (GCD) of two numbers.

Example:

```text
Input:
12 and 18

Output: 6
```

**Q13. Find Array Sum Using Recursion**

Write a recursive method to calculate the sum of all elements in an integer array.

Example:

```text
Array: {10, 20, 30, 40}

Output: 100
```

**Q14. Find Maximum Element Using Recursion**

Write a recursive method to find the largest element in an integer array.

Example:

```text
Array: {10, 45, 20, 80, 30}

Output: 80
```

## **10.4 Dry Run Practice**

For each question, trace the method calls and identify the Base Condition and Returning Phase.

**Q15. Predict the Output**

```java
public class Test {

    static void display(int n) {

        if (n == 0) {
            return;
        }

        System.out.println(n);

        display(n - 1);
    }

    public static void main(String[] args) {

        display(4);
    }
}
```

**Q16. Predict the Output**

```java
public class Test {

    static void display(int n) {

        if (n == 0) {
            return;
        }

        display(n - 1);

        System.out.println(n);
    }

    public static void main(String[] args) {

        display(4);
    }
}
```

**Q17. Predict the Output**

```java
public class Test {

    static int calculate(int n) {

        if (n == 1) {
            return 1;
        }

        return n + calculate(n - 1);
    }

    public static void main(String[] args) {

        System.out.println(calculate(4));
    }
}
```

**Q18. Stack Frame Understanding**

For the following method call:

```java
display(3);
```

Explain:

- How many recursive calls are made?
- When does the Base Condition execute?
- When do the Stack Frames get removed?

## **10.5 Interview-Based Questions**

1. What is Recursion in Java?
2. What is the difference between Recursion and Iteration?
3. Why is a Base Condition important?
4. What happens if a recursive method does not have a Base Condition?
5. What is a Stack Frame?
6. What is the Call Stack?
7. How does Recursion use the Call Stack?
8. What is Stack Overflow?
9. What is the difference between Calling Phase and Returning Phase?
10. Is Recursion always better than Loops? Explain.

## **10.6 Important Practice Instructions**

- First understand the problem.
- Identify the Base Condition.
- Identify the Recursive Condition.
- Write the method step by step.
- Dry run the method with a small input.
- Track method calls and returned values.
- Check the output before moving to the next problem.

**Important:** Try solving the questions yourself before checking solutions. Focus on understanding the execution flow rather than memorizing the code.

## **10.7 Quick Revision**

| Topic | What to Remember |
|---|---|
| Stack | Follows LIFO. |
| Stack Frame | Created for each method call. |
| Call Stack | Manages method execution. |
| Recursion | A method calling itself. |
| Base Condition | Stops recursion. |
| Recursive Condition | Calls the method again. |
| Calling Phase | Recursive calls are created. |
| Returning Phase | Pending calls complete. |
| Dry Run | Manually traces program execution. |
