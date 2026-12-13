# Student Management System

## A. Project Overview

### Purpose and Role of Each Class
This project is a Java-based student and course management application that stores student records, tracks academic performance, and manages course enrollments.

* **`Student`**: Represents an individual student record with core attributes (`name`, `id`, `major`, `gpa`, `credits`), getters/setters, GPA validation (`0.0` to `4.0`), GPA/credit update methods, scholarship/honors eligibility check, and string formatting.
* **`Course`**: Represents a course with its name, instructor, and student capacity, storing enrolled `Student` objects in a fixed-size array and providing methods to add students and calculate average/top GPA metrics.
* **`Main`**: Acts as the entry point of the program where `Student` and `Course` objects are created, GPA and credits are updated, methods are invoked, and summary statistics (highest GPA student, honors/scholarship count, and total credits) are displayed.

### Object-Oriented Concepts Used
The project applies core object-oriented programming concepts in Java:
* **Classes and Objects**: Modeling real-world entities (`Student` and `Course`) and instantiating them with concrete data.
* **Encapsulation**: Keeping fields `private` and controlling access and updates through getters, setters, and validation rules (such as keeping GPA within the `0.0–4.0` range).
* **Constructors**: Initializing object state cleanly upon creation.
* **Arrays of Objects & Composition**: Storing `Student` references inside `Course` to model a course having a roster of students.

---

## B. Class Descriptions

### `Student` Class
* **Fields**:
  * `name` (`String`) — student's full name.
  * `id` (`String`) — unique student identifier.
  * `major` (`String`) — student's field of study.
  * `gpa` (`double`) — grade point average (validated to stay between `0.0` and `4.0`).
  * `credits` (`int`) — earned academic credits.
* **Constructor**:
  * Accepts `name`, `id`, and `major` to initialize a student record.
* **Methods**:
  * Getters and setters for accessing and updating fields safely (including GPA bounds validation between `0.0` and `4.0`).
  * Methods to update/add GPA and credits.
  * Scholarship/honors check method to determine whether a student qualifies/remains on scholarship or honors status.
  * `toString()` to return a readable representation of the student's details.

### `Course` Class and Composition
* **Fields**:
  * `courseName` (`String`) — name of the course.
  * `instructor` (`String`) — name of the course instructor.
  * `students` (`Student[]`) — array holding enrolled `Student` objects up to the course capacity.
* **Constructor**:
  * Accepts `courseName`, `instructor`, and `capacity` (array size) to initialize course metadata and allocate the `Student[]` array for tracking enrollment.
* **Composition Relationship**:
  * `Course` uses **composition** with `Student` by maintaining a `Student[]` array of enrolled students as part of the course's structure and tracking student data and GPA metrics across the roster (such as adding students and computing course GPA statistics).

---

## C. Compilation and Execution Instructions

Run the commands below from the directory containing your `.java` source files (for example, the `src` folder, or run `Main` directly via your IDE/VS Code):

```bash
javac *.java
java Main

![alt text](image.png)
![alt text](image-1.png)
![alt text](image-2.png)

## E. Reflection

Through building this project, I gained hands-on experience with getters and setters, saw clearly how separate classes interact with one another, and got practical exposure to Git and GitHub by writing some of my first commits. Along the way, I ran into challenges working out class logic and getting used to writing a multi-class program rather than putting everything into a single file, including an initial mix-up over method placement—realizing that helper methods belong inside the `Main` class, outside the `main(...)` method itself.

Encapsulation stands out to me in Java because protecting internal state feels practical and reassuring given real-world data leak stories, and learning that Java has automatic garbage collection is a major plus as well. More broadly, OOP appeals to me because in the future—at least in theory for now—it can let me take open-source AI tools, inherit or extend parts or all of them, and adapt them to my own needs.