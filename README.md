# Ternary Operator in Java

This repository contains Java programs that demonstrate the use of the **Ternary Operator**. It is a shorthand way of writing simple `if-else` conditions in a single line.

## 🔹 Operator Syntax

condition ? expression1 : expression2

- If the condition is `true` → `expression1` is executed  
- If the condition is `false` → `expression2` is executed  

## 🔹 Description

The programs in this repository help beginners understand how the ternary operator works in Java. It simplifies decision-making and reduces the number of lines of code compared to traditional `if-else` statements.

## 🔹 Features

- Simple and clean code  
- Beginner-friendly examples  
- Reduces code length  
- Easy conditional handling  

## 🔹 Example

```java
int a = 10;
int b = 20;

int max = (a > b) ? a : b;
System.out.println("Maximum value: " + max);

String result = (a % 2 == 0) ? "Even" : "Odd";
System.out.println("Number is: " + result);
