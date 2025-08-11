# Student Management System

A simple Java program to manage student records using command line interface.

## What it does

- Add new students
- View all students
- Search student by ID
- Update student information
- Delete students

## Requirements

- Java 8 or higher

## How to run

1. Save the code as `StudentCRUDSystem.java`
2. Compile: `javac StudentCRUDSystem.java`
3. Run: `java StudentCRUDSystem`

## How to use

When you run the program, you'll see a menu:

```
--- Menu ---
1. Add Student
2. View All Students
3. View Student by ID
4. Update Student
5. Delete Student
6. Exit
```

Just enter the number for what you want to do.

## Student Information

Each student has:
- **ID**: Unique number for each student
- **Name**: Student's name
- **Marks**: Score between 0-100

## Examples

**Adding a student:**
```
Enter Student ID: 1
Enter Student Name: John
Enter Student Marks: 85
```

**Viewing students:**
```
ID: 1, Name: John, Marks: 85.00
ID: 2, Name: Mary, Marks: 92.00
```

## Important Notes

- Student IDs must be unique
- Marks must be between 0 and 100
- Data is lost when you close the program
- Type "yes" to confirm deletions

## Common Problems

- **"Invalid choice"**: Enter only numbers 1-6
- **"Student already exists"**: Use a different ID
- **"No student found"**: Check if the ID is correct
- **Number errors**: Enter valid numbers only

That's it! Simple student management made easy.
