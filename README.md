# dcit201-assignment1-java--22492681-
Pius Fiebor Seyram Korku - 22492681
The link to the repository - https://github.com/Pizzy83/dcit201-assignment1-java--22492681-.git
Question 1 can be run by running the WalletTest.java file in an appropriate java IDE 
Output of question 1
----Valid Desopit----
You have deposited 3000.0 Your current balance is: 3000.0
You have deposited 2500.0 Your current balance is: 2500.0
----Invalid Desopit----
Check the amount: The amount invalid or You may have surpassed your daily limit
Transaction failed
----Withdrawal with a wrong Pin----
Failed transaction: Check your pin
----A Successful Withdrawal----
You have withdrawn 100.0 Your current balance is: 2900.0
----A transfer between wallets ----
You have sent 2000.0 to Ama Mensah
Your current balance is: 500.0
----A Withdrawal larger than the balance----
Failed tansaction:  Insufficient balance
----A withdrawal that breaks the daily limit ----
DAILY LIMIT REACHED
----Changing Old Pin  ----
Successful Pin Change

Owner's Name: Ama Mensah
Phone Number: 024****008
Balance:  GHS 4900.00.
 

Owner's Name: Ben Simmons
Phone Number: 054****316
Balance:  GHS 500.00.
 
Exception in thread "main" java.lang.IllegalArgumentException: The number must start with 0 and have ten characters
        at MomoWallet.<init>(MomoWallet.java:22)
        at WalletTest.main(WalletTest.java:60)

 Output of question 2 
 Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 19.00

Reg: GT-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 42.00

Reg: AS-9012-22 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 50.00

Reg: GW-3456-24 | Capacity: 33 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20 km: GHS 75.00

Output of question 3 
S001 | Ama Mensah | Salaried | GHS 4000.00
H002 | Kofi Boateng | Hourly | GHS 3560.00
C003 | Esi Owusu | Commission | GHS 3000.00
I004 | Yaw Asante | Intern | GHS 1200.00

Total payroll: GHS 11760.00
Bonus (default 10%): GHS 400.00
Bonus (15%): GHS 600.00

Ama Mensah is on a fixed amount.
Kofi Boateng worked 172.0 hours.
Esi Owusu sold GHS 30000.00.
Yaw Asante is on a fixed amount.

Output of question 4
MS to 0241234567: Lectures start on Monday. (GHS 0.05)
SMS to 0209876543: Reminder: course registration ... (GHS 0.10)
Email to ama@uni.edu.gh: Your exam timetable has been p... (GHS 0.00)
Push to tok_abc12345: New grade posted. (GHS 0.00)
FAILED: invalid SMS recipient: 12345
Total cost: GHS 0.15

SMS to 0241234567 scheduled for 2027-01-11 08:00
SMS to 0209876543 scheduled for 2027-01-11 08:00
Email to ama@uni.edu.gh scheduled for 2027-01-11 08:00

Answers to the README part of each question 
Question 1
//Why there is no setBalance() and getPin() - This is because  this are fields that should not be handle by the client or else he or she may be able to place any amount in their account.
//Why the balance field in public - this because we want changes to be made by authorized persons through a valid way such as the getBalance function.

Question 2 
Class Hierarchy
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus

    Trying to overide getRegistrationNumber() in Taxi
    Exception in thread "main" java.lang.IncompatibleClassChangeError: class Taxi overrides final method Vehicle.getRegistrationNumber()Ljava/lang/String;
        
    Explanation
getRegistrationNumber() is declared final in Vehicle. A subclass inherits a final method and can call it, but cannot replace it, so the compiler rejects the override.

 Question 3 
Staff Payroll



 Compile-time polymorphism (overloading)

Payroll has two methods named calculateBonus:

- `calculateBonus(Employee e)`
- `calculateBonus(Employee e, double percent)`

The compiler chooses between them from the arguments in the call, before the
program runs.

 Run-time polymorphism (overriding)

- `calculatePay()` is overridden in `HourlyEmployee` and `CommissionEmployee`.
- `getRole()` is overridden in `HourlyEmployee`, `CommissionEmployee` and `Intern`.
- `toString()` in `Employee` overrides `Object.toString()`.

These take effect in `e.calculatePay()` inside `totalPayroll` and
`calculateBonus`, in `System.out.println(e)`, and in the `getRole()` and
`calculatePay()` calls inside `toString()`.

Why each role is correct in an Employee[] array

The array type is the type of the references. Each element still refers to an
object of its own class. The compiler only checks that `Employee` has the
method being called. When the program runs, Java uses the object's actual classx
to choose which version to execute (dynamic dispatch). This also happens for the
calls inside `Employee.toString()`, because they are made on `this`, which is
the subclass object. So an intern prints "Intern", even though `toString()` is
written in `Employee`.


Question 4 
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
 

