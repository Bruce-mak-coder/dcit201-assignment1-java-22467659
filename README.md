# DCIT 201 Assignment 1: OOP Principles in Java

- Name: Julius Asamoah Darko
- Student ID: 22467659
- Repository: https://github.com/Bruce-mak-coder/dcit201-assignment1-java-22467659

Requires Java 16 or later (pattern matching with instanceof).

## Question 1: Encapsulation

How to run:

```
cd q1-encapsulation
javac *.java
java WalletTest
```

Output:

```
Deposit 8000: true
Deposit -50 (should fail): false
Deposit 0 (should fail): false
Withdraw, wrong PIN (should fail): false
Withdraw 0 (should fail): false
Withdraw 500: true
Transfer 300 to Kofi: true
Transfer to null (should fail): false
Transfer to self (should fail): false
Kofi withdraws 1000, more than balance (should fail): false
Ama withdraws 4500, over daily limit (should fail): false
Change PIN, wrong old PIN (should fail): false
Change PIN, bad new PIN (should fail): false
Change PIN: true
Withdraw with old PIN (should fail): false
Withdraw with new PIN: true
Caught: Phone number must be 10 digits starting with 0
Caught: PIN must be exactly 4 digits
Ama's phone: 024****567, transactions: 4
Kofi's transactions: 1
Ama Mensah (024****567): GHS 7190.00
Kofi Boateng (020****543): GHS 300.00
```

### Why there is no setBalance() and no getPin()

The balance should only change through deposit, withdraw and transfer, because those methods check the rules. A setBalance() would let any code set any amount, skipping the PIN, the balance check, the daily limit and the transaction count. A getPin() would let any code read the PIN and then use it to withdraw money. The class only needs to check a PIN, never to hand it out.

If balance were public, code could write `wallet.balance = 1000000;` or make it negative. Money could appear or disappear with no record.
## Question 2: Inheritance

How to run:

```
cd q2-inheritance
javac *.java
java VehicleTest
```

Output:

```
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 19.00
Reg: GW-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00
Reg: AS-2468-22 | Capacity: 50 | Company: STC
Fare for 20 km: GHS 70.00
Reg: GT-1357-25 | Capacity: 35 | Company: VIP Transport | Wi-Fi: Yes
Fare for 20 km: GHS 105.00
```

### Class hierarchy

```
Vehicle
|-- Trotro
|-- Taxi
+-- IntercityBus
    +-- VipBus
```

### Overriding getRegistrationNumber() in Taxi

```
Taxi.java:22: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() { return "X"; }
                  ^
  overridden method is final
1 error
```

The method is declared `final` in Vehicle, so no subclass may override it. This guarantees that every vehicle reports its registration number in the same way.
## Question 3: Polymorphism

How to run:

```
cd q3-polymorphism
javac *.java
java PayrollTest
```

Output:

```
S001 | Akosua Owusu | Salaried | GHS 4000.00
S002 | Yaw Asante | Hourly | GHS 3500.00
S003 | Efua Sam | Commission | GHS 2500.00
S004 | Kwame Addo | Intern | GHS 1200.00
Total payroll: GHS 11200.00
Default bonus for Akosua Owusu: GHS 400.00
15% bonus for Akosua Owusu: GHS 600.00
Akosua Owusu is on a fixed amount
Yaw Asante worked 170.0 hours
Efua Sam sold GHS 20000.00
Kwame Addo is on a fixed amount
```

### Compile-time and run-time polymorphism

Compile-time polymorphism is method overloading: `calculateBonus(Employee e)` and `calculateBonus(Employee e, double percent)`. The compiler chooses between them from the arguments.

Run-time polymorphism is method overriding: `calculatePay()` and `getRole()` in the subclasses. Java chooses the version while the program runs.

### Why each employee prints the correct role

An `Employee[]` holds references of type Employee, but each one points to a real HourlyEmployee, CommissionEmployee, Intern or Employee object. When toString() calls getRole(), Java runs the version belonging to the actual object, not the array type. This is called dynamic method dispatch.
## Question 4: Abstraction

How to run:

```
cd q4-abstraction
javac *.java
java NotificationTest
```

Output:

```
SMS to 0241234567: Lab starts at 2pm. (cost GHS 0.05)
Email to student@st.ug.edu.gh: Your DCIT 201 assignment has b... (cost GHS 0.00)
Push to tok_abc12345: New notice from the faculty (cost GHS 0.00)
FAILED: invalid SMS recipient: 12345
SMS to 0209876543: AAAAAAAAAAAAAAAAAAAAAAAAAAAAAA... (cost GHS 0.10)
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2027-01-15 09:00
Email to student@st.ug.edu.gh scheduled for 2027-01-15 09:00
SMS to 0209876543 scheduled for 2027-01-15 09:00
```

### Trying new Notification(...)

```
NotificationTest.java:5: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("a", "b");
                         ^
1 error
```

Notification is abstract. getChannel(), isValidRecipient() and getCost() have no bodies, so a plain Notification object would be incomplete.

### Abstract class and interface

Notification is an abstract class because all notifications share state (recipient and message), a constructor, getters and the same final send() method. Schedulable is an interface because it only describes an ability that some types have. SMS and email can be scheduled but push cannot, and a class can extend only one class while implementing interfaces.
## AI use statement

NO AI tool was used