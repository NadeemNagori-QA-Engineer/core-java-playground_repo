# **6. Method Overloading**

## **6.1 What is Method Overloading?**

**Definition (English):**

Method overloading is a feature in Java that allows us to create multiple methods with the same name but different parameter lists within the same class.

**Hinglish:**

Method overloading ka matlab hai ek hi class mein same name ke multiple methods create karna, lekin unke parameters different hone chahiye.

Method overloading helps us perform similar operations using the same method name.

### **Example: Without Method Overloading**

```java
public class WithoutOverloading {

    static void addTwoNumbers(int a, int b) {
        System.out.println(a + b);
    }

    static void addThreeNumbers(int a, int b, int c) {
        System.out.println(a + b + c);
    }

    public static void main(String[] args) {

        addTwoNumbers(10, 20);
        addThreeNumbers(10, 20, 30);

    }
}
```

**Output:**

```text
30
60
```

Yahan addition ke liye do different method names use kiye gaye hain.

### **Example: With Method Overloading**

```java
public class MethodOverloading {

    static void add(int a, int b) {
        System.out.println(a + b);
    }

    static void add(int a, int b, int c) {
        System.out.println(a + b + c);
    }

    public static void main(String[] args) {

        add(10, 20);
        add(10, 20, 30);

    }
}
```

**Output:**

```text
30
60
```

**Explanation:**

- Dono methods ka naam `add()` hai.
- First method two integer parameters accept karta hai.
- Second method three integer parameters accept karta hai.
- Java arguments ke according decide karta hai ki kaunsa method execute karna hai.

**Hinglish:**

Method ka naam same hai, lekin parameters different hain. Isliye Java correct method identify kar leta hai.

## **6.2 Method Overloading Rules**

Java mein method overloading ke kuch important rules hain.

### **Rule 1: Different Number of Parameters**

```java
static void display(int a) {
    System.out.println(a);
}

static void display(int a, int b) {
    System.out.println(a + b);
}
```

### **Rule 2: Different Data Types of Parameters**

```java
static void display(int a) {
    System.out.println(a);
}

static void display(String name) {
    System.out.println(name);
}
```

### **Rule 3: Different Order of Parameters**

```java
static void display(int a, String name) {
    System.out.println(a + " " + name);
}

static void display(String name, int a) {
    System.out.println(name + " " + a);
}
```

### **Rule 4: Changing Only Return Type Is Not Method Overloading**

```java
static int add(int a, int b) {
    return a + b;
}

// Invalid: Only return type is different
static double add(int a, int b) {
    return a + b;
}
```

**Important:**

Above code compile nahi hoga, kyunki dono methods ka name aur parameter list same hai. Sirf return type change karne se method overloading nahi hoti.

## **6.3 Practical Example of Method Overloading**

```java
public class Calculator {

    static int add(int a, int b) {
        return a + b;
    }

    static double add(double a, double b) {
        return a + b;
    }

    static int add(int a, int b, int c) {
        return a + b + c;
    }

    public static void main(String[] args) {

        System.out.println(add(10, 20));

        System.out.println(add(10.5, 20.5));

        System.out.println(add(10, 20, 30));

    }
}
```

**Output:**

```text
30
31.0
60
```

**Explanation:**

| Method Call | Executed Method |
|---|---|
| `add(10, 20)` | `add(int, int)` |
| `add(10.5, 20.5)` | `add(double, double)` |
| `add(10, 20, 30)` | `add(int, int, int)` |

## **6.4 Important Points About Method Overloading**

1. Method overloading is also known as compile-time polymorphism.
2. Overloaded methods must have different parameter lists.
3. Method names remain the same.
4. Parameters can differ by number, data type, or order.
5. Changing only the return type is not enough.
6. Overloaded methods can have different return types if their parameter lists are also
7. Java selects the appropriate overloaded method during compilation based on the method call and applicable argument types.

