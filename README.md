# DCIT 201 Assignment 1: Object-Oriented Programming Principles in Java

- **Name:** David Iphy
- **Student ID:** 22452319
- **Repository:** https://github.com/Iph22/dcit201-assignment1-java-22452319

## How to run

You need Java 16 or newer. Start each set of commands from the top folder of the repository.

| Question | Commands |
|---|---|
| 1. Encapsulation | `cd q1-encapsulation`, `javac *.java`, `java WalletTest` |
| 2. Inheritance | `cd q2-inheritance`, `javac *.java`, `java VehicleTest` |
| 3. Polymorphism | `cd q3-polymorphism`, `javac *.java`, `java PayrollTest` |
| 4. Abstraction | `cd q4-abstraction`, `javac *.java`, `java NotificationTest` |

## Question 1: Encapsulation

### Output

```
--- Deposits ---
Deposit 8000: true
Deposit -50: false
--- Withdrawals ---
Withdraw 100 with wrong PIN: false
Withdraw 0: false
Withdraw 500: true
Withdraw 20000 (more than balance): false
--- Transfers ---
Transfer 1000 to Kofi: true
Transfer to null: false
Transfer to same wallet: false
--- Daily limit ---
Balance before: 6500.0
Withdraw 4000 (breaks daily limit): false
Withdraw 3500 (exactly at the limit): true
--- Change PIN ---
Wrong old PIN: false
New PIN too short: false
Correct change: true
Withdraw 50 with old PIN: false
Withdraw 50 with new PIN: true
--- Invalid wallets ---
Error: Phone number must be 10 digits starting with 0
Error: PIN must be exactly 4 digits
--- Final wallets ---
Ama Mensah (024****567): GHS 3000.00
Transactions: 4
Kofi Boateng (020****543): GHS 950.00
Transactions: 2
```

### Why there is no setBalance() and no getPin()

A `setBalance()` method would let any code change the balance to any value without a deposit or a withdrawal. The balance should only change through `deposit()`, `withdraw()` and `transfer()`, because those methods check the rules.

The PIN is secret. With a `getPin()` method, any code could read the PIN and use it to withdraw money. The class only needs to check whether a PIN is correct, so it never has to give it out.

If `balance` were public, any class could write `wallet.balance = 1000000` or make it negative. This would skip the PIN check and the daily limit, and the transaction count would be wrong.

## Question 2: Inheritance

### Output

```
Reg: GR-1234-24 | Capacity: 15
Fare for 20.0 km: GHS 35.00

Reg: GT-2345-23 | Capacity: 15 | Route: Madina - Circle
Fare for 20.0 km: GHS 19.00

Reg: GE-3456-22 | Capacity: 4 | A/C: Yes
Fare for 20.0 km: GHS 48.00

Reg: GN-4567-21 | Capacity: 4 | A/C: No
Fare for 20.0 km: GHS 40.00

Reg: AS-5678-24 | Capacity: 50 | Company: STC
Fare for 20.0 km: GHS 70.00

Reg: GW-6789-25 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20.0 km: GHS 105.00
```

### Class hierarchy

```
Vehicle
|-- Trotro
|-- Taxi
|-- IntercityBus
    |-- VipBus
```

### Overriding getRegistrationNumber() in Taxi

```
Taxi.java:34: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

`getRegistrationNumber()` is marked `final` in `Vehicle`. A final method cannot be overridden, so the compiler stops with an error. This makes sure every vehicle returns its real registration number.

## Question 3: Polymorphism

### Output

```
S001 | Ama Mensah | Salaried | GHS 4500.00
   Ama Mensah is on a fixed amount
S002 | Kofi Boateng | Hourly | GHS 3500.00
   Kofi Boateng worked 170.0 hours
S003 | Esi Owusu | Commission | GHS 2750.00
   Esi Owusu sold GHS 15000.00
S004 | Yaw Asante | Intern | GHS 1200.00
   Yaw Asante is on a fixed amount

Total payroll: GHS 11950.00
Bonus for Ama Mensah (10%): GHS 450.00
Bonus for Ama Mensah (15%): GHS 675.00
```

### Compile-time and run-time polymorphism

**Compile-time:** the two `calculateBonus` methods in `Payroll` are overloaded. They have the same name but different parameters, so the compiler picks one by looking at the arguments.

**Run-time:** `calculatePay()` and `getRole()` are overridden in the subclasses. Java picks the version to run while the program is running. This happens in `totalPayroll()` and in `toString()`.

Each employee prints the correct role because Java looks at the actual object, not the type of the array. The array type is `Employee[]`, but the object inside may be an `Intern`, so `getRole()` runs the `Intern` version.

## Question 4: Abstraction

### Output

```
Long message length: 188
--- Sending ---
SMS to 0241234567: Lab starts at 9am (GHS 0.05)
SMS to 0209876543: Dear student, the DCIT 201 lec... (GHS 0.10)
FAILED: invalid SMS recipient 12345
Email to ama@st.ug.edu.gh: Your assignment has been marke... (GHS 0.00)
FAILED: invalid Email recipient ama.ug.edu.gh
Push to tok_abc12345: New notice posted (GHS 0.00)
FAILED: invalid Push recipient tok_1
Total cost: GHS 0.15
--- Scheduling ---
SMS to 0241234567 scheduled for 2027-01-15 08:00
SMS to 0209876543 scheduled for 2027-01-15 08:00
Email to ama@st.ug.edu.gh scheduled for 2027-01-15 08:00
```

### Trying new Notification(...) in main

```
NotificationTest.java:9: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hello");
                         ^
1 error
```

`Notification` is abstract, so it is not a complete class. It has no code for `getChannel()`, `isValidRecipient()` and `getCost()`. Java does not allow an object to be made from it, only from a subclass that completes those methods.

### Why Notification is an abstract class and Schedulable is an interface

All notifications share the same fields (`recipient` and `message`) and the same `send()` code. An abstract class can hold these, so they are written once.

`Schedulable` only describes something a class can do. It has no fields or shared code, and not every notification can do it: SMS and email can be scheduled, but push cannot. A class can extend only one class but can also implement interfaces, so SMS and email can be both a `Notification` and `Schedulable`.

## AI use statement

I used Claude (an AI tool) for this assignment. Claude drafted this README, including the written answers, and explained concepts I found confusing like polymorphism.
