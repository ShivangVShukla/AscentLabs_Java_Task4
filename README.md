# AscentLabs_Java_Task4

# Mess Bill Splitter

A Java console-based application that helps hostel students
manage shared mess and hostel expenses.

## Features

- Register multiple members.
- Record expenses with payer, amount and description.
- Automatically split expenses equally.
- Maintain individual balances using HashMap.
- Store expense history using ArrayList.
- Display who owes whom.
- Generate settlement suggestions.

## Technologies Used

- Java
- ArrayList
- HashMap
- Collections Framework
- Object-Oriented Programming

## Project Structure

```text
AscentLabs_Java_Task4/
│
├── src/
│   ├── Main.java
│   ├── Expense.java
│   └── MessBillSplitter.java
│
└── README.md
```

## How to Run

Make sure Java JDK is installed.

Compile:

```bash
javac -d out src/*.java
```

Run:

```bash
java -cp out Main
```

## Sample Output

```text
========== MEMBER BALANCES ==========

Shivang    Gets back: Rs.500.00
Rahul      Owes: Rs.100.00
Aman       Owes: Rs.400.00

========== SETTLEMENT SUMMARY ==========

Rahul pays Shivang: Rs.100.00
Aman pays Shivang: Rs.400.00
```

## Concepts Learned

- ArrayList for storing expenses.
- HashMap for maintaining balances.
- Iterating and updating collections.
- Encapsulation through the Expense class.
- Separating business logic from the main program.

## Developed As

Ascent Labs - Java Internship
Task 4: Mess Bill Splitter
