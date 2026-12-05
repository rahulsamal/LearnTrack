JVM Basics – Understanding Java

1. What is JDK?

JDK stands for Java Development Kit.

It is a software development package used to write, compile, and run Java programs.

It includes:

Java compiler (javac)

Java Runtime Environment (JRE) components

Development tools required for Java programming

In simple words, JDK is required when we want to develop Java applications.

2. What is JRE?

JRE stands for Java Runtime Environment.

It provides the environment required to run Java applications.

It includes:

JVM (Java Virtual Machine)

Java class libraries

Other supporting files required to execute Java programs

In simple words, JRE helps us run Java applications but does not include the Java compiler used to develop them.

3. What is JVM?

JVM stands for Java Virtual Machine.

It is responsible for executing Java bytecode.

When we compile a Java program, the Java compiler converts the source code into bytecode. The JVM reads this bytecode and executes it on the operating system.

The JVM also manages memory, performs garbage collection, and provides runtime security.

4. What is Bytecode?

Bytecode is the machine code which is understandable by the computer.

For example, when we compile:

public class HelloWorld {
public static void main(String[] args) {
System.out.println("Hello World!");
}
}

Using the command:

javac HelloWorld.java

The compiler generates:

HelloWorld.class

This .class file contains Java bytecode.

The JVM executes this bytecode to run the program.

5. Write Once, Run Anywhere

Java follows the principle of "Write Once, Run Anywhere" (WORA).

This means that a Java program can be written and compiled once into bytecode, and the same bytecode can run on different operating systems such as Windows, Linux, and macOS, provided a compatible JVM is available.

For example, if we compile a Java application on Windows, we do not need to rewrite the source code to run it on Linux. The JVM on Linux can execute the same bytecode.

This platform independence is one of the major advantages of Java.

6. Difference Between JDK, JRE, and JVM

Component

Purpose

JDK

Used to develop, compile, and run Java programs

JRE

Provides the environment to run Java applications

JVM

Executes Java bytecode