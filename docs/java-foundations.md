# Java foundations

## Classes and object state

A class defines a type. Instance fields belong to individual objects, while static fields belong to the class. Methods operate on state or compute a result. A constructor initializes a new instance and can delegate to another constructor with `this(...)`.

Keep an object's invariants visible. For example, if a quantity cannot be negative, validate it when constructing or changing the object. Private fields allow the class to control these changes.

## The four common OOP ideas

| Idea | Meaning | Example to explore |
| --- | --- | --- |
| Encapsulation | Control access to state | Keep a vehicle's price private and validate updates. |
| Abstraction | Expose the relevant contract | Define what a vehicle can do without exposing every detail. |
| Inheritance | Derive a subtype | The truck extends the vehicle. |
| Polymorphism | Use a common type for different implementations | A vehicle reference can point to a truck. |

Inheritance creates a tight relationship between types. Composition lets one object hold another as a collaborator. Ask whether the relationship really represents an "is a" or a "has a" relationship.

## Overloading and overriding

Overloading gives methods or constructors the same name with different parameter lists. The compiler chooses an applicable overload from the declared types. Overriding provides a subtype implementation of an inherited instance method. Runtime dispatch selects the implementation.

## Collections

Use a `List` for an ordered sequence, a `Set` for unique elements and a `Map` for key-value associations. The choice of implementation affects ordering and performance. Objects used as hash keys need consistent `equals` and `hashCode` behavior.

```java
List<String> courses = new ArrayList<>();
courses.add("Java");
courses.add("Spring");
for (String course : courses) {
    System.out.println(course);
}
```

This example requires imports from `java.util`. Try a `Set` and observe what happens when a value is added twice.

## Exceptions and resources

Checked exceptions must be handled or declared. Runtime exceptions do not have that compile-time requirement. Use try-with-resources for objects that implement `AutoCloseable`, including streams and sockets. Preserve the cause when translating an exception.

## Threads and blocking I/O

The socket chat has separate reader and writer threads. Shared state can change between threads. Coordinate shutdown explicitly and avoid assuming that closing a socket unblocks a console read.

## Points to remember

- Reference type determines which members are accessible at compile time.
- Runtime type determines the overriding instance method that executes.
- Java passes values, including copies of object references.
- Use interfaces to express contracts and composition to assemble collaborators.
- Resource cleanup belongs on success and failure paths.

## Practice and review

1. Add a second vehicle subtype and call an overridden method through a vehicle reference.
2. Store students in a list and look them up by ID using a map.
3. Explain why assigning a new object to a method parameter does not change the caller's reference.
4. Describe how the chat can end when either peer disconnects.

Continue with [Java OOP basics](../java-oop-basics/README.md) and [Java socket chat](../java-socket-chat/README.md). See the [Java learning site](https://dev.java/learn/) for more examples.
