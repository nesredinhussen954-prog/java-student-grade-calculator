# Java Student Grade Calculator

A beginner-friendly Java console application that calculates a student's average mark
and displays a letter grade.

## Features
- Accepts a student's name
- Reads marks for three subjects
- Calculates the average
- Displays a simple letter grade

## Requirements
- Java JDK 21 or later

## How to run

Open a terminal in the project folder and run:

```bash
javac -d out src/Main.java
java -cp out Main
```

## Example

```text
Enter student name: Hana
Enter mark for Java: 85
Enter mark for Mathematics: 78
Enter mark for Networking: 92

Student: Hana
Average: 85.00
Grade: A
```

## Grade scale
- A: 80–100
- B: 70–79
- C: 60–69
- D: 50–59
- F: below 50

This is a small learning project. You can improve it by adding more subjects,
input validation, saving results to a file, or connecting it to a database.
