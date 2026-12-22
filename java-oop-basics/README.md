# Java OOP basics

Small examples of object creation, constructors and inheritance.

## Concepts

An object combines state and behavior. A class defines the fields and methods available to its instances. In this example, `Student` holds an ID, name and city. Each new student has its own instance fields.

### Constructors and overloading

Constructors initialize an object when `new` is used. They have the class name and no return type. The three `Student` constructors accept no arguments, an ID, or an ID and name. The compiler selects an overload from the argument types.

```java
Student first = new Student();
Student second = new Student(34);
Student third = new Student(35, "Sam");
```

These statements belong in the `oops` package or require an import. The fields in the example have package access, so code outside that package cannot access them directly.

### Inheritance and overriding

`truck extends vehicle` creates a subtype. A truck inherits accessible behavior such as `run()` and overrides the model and colour setters. An overridden instance method is selected using the runtime type of the object.

```java
vehicle transport = new truck();
transport.setModel("Example");
```

The variable has type `vehicle`, while the object is a `truck`. The truck implementation runs. A superclass reference cannot directly call methods declared only in the subclass.

### Encapsulation

Encapsulation controls access to state. The sample uses package-visible fields for teaching. A next step is to make fields private and expose methods that enforce valid values. Keep object construction and state changes consistent.

## Walk through the code

1. Open `src/oops/Student.java` and compare the constructor arguments.
2. Follow `demo.main` as it creates students and calls `study()`.
3. Compare `vehicle.java` with `truck.java` to identify inherited and overridden methods.
4. Change the reference type in a local copy and predict which method runs.

## Worked example

Create a `Student` with the ID constructor, then compare it with an object made using the no-argument constructor. The ID constructor assigns the supplied ID immediately. In `demo`, the first student is populated after construction and `study()` prints a message using its name.

For dispatch, assign a `truck` to a `vehicle` variable and call `setModel`. The truck implementation prints its model message. The declared type still controls which methods the compiler permits.

Predict the messages before running `oops.demo`. Then add an accessor for price and explain how a private field changes access from the demo.

## Points to remember

- A class is a type. An instance is an object of that type.
- Constructors can be overloaded. Methods can be overloaded or overridden.
- Overloading is selected at compile time. Overridden instance methods use dynamic dispatch.
- An `extends` relationship should describe a meaningful subtype.
- The original class names use lowercase letters. Java convention normally uses PascalCase for classes.

## Check your understanding

**Why does `transport.setModel` call the truck method?** The runtime object is a truck and the method overrides the superclass method.

**What happens if no constructor is declared?** Java supplies a default no-argument constructor. Declaring any constructor removes that automatic default.

## Practice

Add a method to print a vehicle's price. Then make the fields private and update the subclass to use superclass methods. Predict the output before running the demo.

## Further reading

The [Java classes and objects guide](https://dev.java/learn/classes-objects/) covers class members, constructors and object creation.

## Source links

- [Student.java](src/oops/Student.java)
- [vehicle.java](src/oops/vehicle.java)
- [truck.java](src/oops/truck.java)
- [demo.java](src/oops/demo.java)

## Related study guides

- [Java foundations](../docs/java-foundations.md)

## Getting started

Build tooling: JDK. Install a compatible JDK and open this folder in IntelliJ IDEA or use the command line.

From this folder, compile with `javac src/oops/*.java`. Then run `java -cp src oops.demo`.
