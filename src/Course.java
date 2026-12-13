public class Course{
    private String courseName;
    private String instructor;
    private Student[] students;

    public Course(String courseName, String instructor, int capacity){
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be greater than 0.");
        }
        this.courseName = courseName;
        this.instructor = instructor;
        this.students = new Student[capacity];
    }
    public String getCourseName() {
        return courseName;
    }
    public String getInstructor() {
        return instructor;
    }

    public void addStudent(Student s, int index) {
    if (s == null) {
        throw new IllegalArgumentException("Student cannot be null.");
    }
    if (index < 0 || index >= students.length) {
        throw new IndexOutOfBoundsException("Index is out of bounds.");
    }
    if (students[index] != null) {
        System.out.println("Student already exists at this index.");
        return;
    }
    students[index] = s;
}
    public double courseAverageGPA() {
    double total = 0.0;
    int count = 0;

    for (int i = 0; i < students.length; i++) {
        if (students[i] != null) {
            total += students[i].getGpa();
            count++;
        }
    }

    if (count == 0) {
        return 0.0;
    }
    return total / count;
}

public Student highestCreditStudent() {
    Student best = null;

    for (int i = 0; i < students.length; i++) {
        if (students[i] != null) {
            if (best == null || students[i].getCredits() > best.getCredits()) {
                best = students[i];
            }
        }
    }

    return best;
}

@Override
public String toString() {
    int count = 0;
    for (int i = 0; i < students.length; i++) {
        if (students[i] != null) {
            count++;
        }
    }

    return "Course{name='" + courseName + '\''
            + ", instructor='" + instructor + '\''
            + ", students=" + count + "/" + students.length + "}";
}

}
