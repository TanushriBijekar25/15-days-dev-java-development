# GradeBook — Student Marks Register

**JIT ACM Student Chapter · 15 Days Dev Challenge 2026 · Java Development · Beginner**

## Problem statement

A teacher needs to record marks for one test and check the class average. Build on this console application so the teacher can find a student, correct a score and reuse the register after closing the program.

## Run locally

Use JDK 21. From the project folder, run these commands in a terminal.

```sh
javac -d . src/Student.java src/Main.java
java Main
```

The application uses only the Java standard library. Records stay in memory until you exit.

## Try the starter

1. Choose **1** and enter roll number **101**, name **Asha Rao** and marks **82**.
2. Choose **1** again and enter **102**, **Kabir Das** and **91**.
3. Choose **2**. Both students should appear with a class average of **86.50/100**.
4. Try adding **101** again. The program should reject the duplicate and keep both original scores.
5. Choose **3** to exit.

Roll numbers range from 1 to 99999. Names must contain text. Marks must be whole numbers between 0 and 100, inclusive.

## Where to start

- [Main.java](src/Main.java) handles menu choices, validates input and calculates the average using an ArrayList.
- [Student.java](src/Student.java) stores one student's details and displays a row in the register.

## Contribution ideas

| Feature | How to check your change |
| --- | --- |
| Search by roll number | Show the matching record or a clear message for a missing roll number. |
| Edit marks | Change Asha's score to 90 and check that the average becomes 90.50. |
| Delete a record | Ask for confirmation and handle an empty register after the last deletion. |
| Show top scorers | List every student tied for the highest score. |
| Sort by marks | Show higher marks first and use roll number to break ties. |
| Save and load records | Restart the program and verify that names with spaces and scores of zero survive. |

Choose one improvement and keep your changes inside this project folder. Include the inputs you tested and the results in your pull request. Your pull request is your submission.
