
# Methods in Java – Learning Roadmap
## 1. Introduction to Methods
   Started
   - What is a Method?
   - Why do we use Methods?
   - Advantages of Methods
   - Types of Methods
## 2. Method Declaration and Calling
   - Method syntax and structure
   - Method declaration
   - Method calling
   - Execution flow
## 3. Parameters and Arguments
   - Parameters vs Arguments
   - Methods with and without parameters
## 4. Return Types
   - What is a return type?
   - Returning values
   - Using returned values
## 5. void Methods
   - What is void?
   - void vs non-void methods
## 6. Method Overloading
   - Same method name with different parameters
   - Overloading rules
   - Practical examples
## 7. Method Stack and Stack Frames
   - Method execution in memory
   - Stack
   - Stack frames
   - Call stack
## 8. Recursion
   - What is recursion?
   - Base condition
   - Recursive condition
## 9. Recursive Methods and Dry Run
   - Execution flow
   - Stack frame creation
   - Step-by-step dry runs
## 10. Practice Problems
    - Beginner
    - Intermediate
    - Advanced
    - Interview-based questions 
    
# **1. Introduction to Methods in Java**

## **1.1 What is a Method?**

**Definition (English):**

A method is a block of code that performs a specific task. It runs when it is called (invoked) from a program.

**Hinglish:**

Method Java mein code ka ek block hota hai jo kisi specific task ko perform karta hai. Method tabhi execute hota hai jab hum usse call karte hain.

**Examples:**

- A method to add two numbers.
- A method to calculate the square of a number.
- A method to check whether a number is even or odd.
- A method to print a welcome message.

### **Real-life Example**

Imagine a washing machine.

Jab aap washing machine ka Start button press karte ho, toh machine washing process start karti hai.

Similarly, Java mein jab hum kisi method ko call karte hain, toh uske andar likha code execute hota hai.

**Simple Understanding:**

- Method = Washing process.
- Method call = Start button press karna.
- Execution = Washing process perform hona.

## **1.2 Why Do We Use Methods?**

Suppose hume kisi program mein 1 se 5 tak numbers print karne hain, aur ye task 3 baar perform karna hai.

Without methods, hume same code baar-baar likhna padega.

### **Without Method**

```java
public class WithoutMethod {
    public static void main(String[] args) {

        // First time
        for (int i = 1; i <= 5; i++) {
            System.out.println(i);
        }

        // Second time
        for (int i = 1; i <= 5; i++) {
            System.out.println(i);
        }

        // Third time
        for (int i = 1; i <= 5; i++) {
            System.out.println(i);
        }
    }
}
```

Yahan same code 3 times repeat ho raha hai.

### **With Method**

```java
public class WithMethod {

    static void printNumbers() {

        for (int i = 1; i <= 5; i++) {
            System.out.println(i);
        }
    }

    public static void main(String[] args) {

        printNumbers();
        printNumbers();
        printNumbers();
    }
}
```

**Output:**

```text
1
2
3
4
5
1
2
3
4
5
1
2
3
4
5
```

**Explanation:**

- Humne `printNumbers()` method sirf ek baar create kiya.
- `main()` method ke andar usse 3 times call kiya.
- Har call par method ka code execute hua.

**Hinglish:**

Ek baar method banao aur jab bhi same task perform karna ho, us method ko call kar lo. Isse same code baar-baar likhne ki zaroorat nahi hoti.

## **1.3 Advantages of Methods**

Methods use karne ke kuch important advantages hain:

| Advantage | Explanation |
|---|---|
| Code Reusability | Same method ko multiple times call kar sakte hain. |
| Code Readability | Code ko samajhna easy ho jaata hai. |
| Reduced Code Repetition | Repeated code likhne ki zaroorat kam hoti hai. |
| Easy Maintenance | Changes ek method mein karke uska effect sabhi calls par milta hai. |
| Modularity | Large program ko small, manageable parts mein divide kar sakte hain. |
| Easy Testing | Individual methods ko separately test karna easier hota hai. |

**Hinglish:**

Methods bade program ko chhote-chhote parts mein divide kar dete hain. Isse coding, debugging aur maintenance easy ho jaati hai.

## **1.4 Important Points About Methods**

1. A method is declared inside a class.
2. A method executes when it is called.
3. A method can accept input through parameters.
4. A method can return a value.
5. A method can be called multiple times.
6. A method can call another method.

In points ko hum aage detail mein cover karenge.

## **1.5 Practice Questions**

Abhi humne sirf method ka introduction, purpose aur benefits cover kiye hain. Isliye practice bhi isi level ki rakhenge.

### **Theory Questions**

1. What is a method in Java?
2. Why do we use methods?
3. What is code reusability?
4. What is modularity?
5. When does a method execute?
6. Can we call the same method multiple times?

### **Practical Questions**

1. Create a method named `welcome()` that prints `Welcome to Java`.
2. Create a method named `printNumbers()` that prints numbers from 1 to 10.
3. Create a method named `showTable()` that prints the multiplication
