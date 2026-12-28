Student Notification Service

 Run

```
javac *.java
java NotificationTest
```

 Trying `new Notification(...)`

I added this line to `main`:

```java
Notification n = new Notification("0241234567", "Hi");
```
//The error message
Cannot instantiate the type Notification

`Notification` doesn't say how `getChannel()`, `isValidRecipient()` or `getCost()` work, so `send()` would have nothing to run. Only subclasses that implement all three can be created. I removed the line so the program compiles.



Every channel is a notification, so they all share `recipient`, `message`, a constructor and the `final` method `send()`. An interface can't have instance fields, constructors or `final` methods, so `Notification` is an abstract class.

Scheduling is an extra ability that only SMS and email have, and it needs no shared code. That makes `Schedulable` a good fit for an interface, since a class can extend only one class but implement many interfaces. Putting `schedule()` in `Notification` would force push notifications to support something they can't do.