public class Main {
    
    // 1. Highest GPA student
public static Student getTopStudent(Student[] arr) {
    Student best = null;

    for (int i = 0; i < arr.length; i++) {
        if (arr[i] != null) {
            if (best == null || arr[i].getGpa() > best.getGpa()) {
                best = arr[i];
            }
        }
    }

    return best;
}

// 2. Number of honors students
public static int countHonors(Student[] arr) {
    int count = 0;

    for (int i = 0; i < arr.length; i++) {
        if (arr[i] != null && arr[i].isHonors()) {
            count++;
        }
    }

    return count;
}

// 3. Total credits earned
public static int totalCredits(Student[] arr) {
    int sum = 0;

    for (int i = 0; i < arr.length; i++) {
        if (arr[i] != null) {
            sum += arr[i].getCredits();
        }
    }

    return sum;
}

    public static void main(String[] args) {
        Student s1 = new Student("Daniyar", "S001", "Data Science");
        Student s2 = new Student("Amir", "S002", "Data Science");
        Student s3 = new Student("Aibek", "S003", "Data Science");
        Student s4 = new Student("Alibek", "S004", "Data Science");
        Student s5 = new Student("Aibolat", "S005", "Data Science");
    
    System.out.println("Start");
    System.out.println(s1);
    System.out.println(s2);
    System.out.println(s3);
    System.out.println(s4);
    System.out.println(s5);

    s1.updateGPA(3.65);
    s1.addCredits(6);

    s2.updateGPA(3.90);
    s2.addCredits(3);

    s3.updateGPA(3.75);
    s3.addCredits(4);

    s4.updateGPA(3.80);
    s4.addCredits(5);

    s5.updateGPA(3.95);
    s5.addCredits(4);

    System.out.println("\nAfter updates:");
    System.out.println(s1);
    System.out.println(s2);
    System.out.println(s3);
    System.out.println(s4);
    System.out.println(s5);
    System.out.println("s1 honors: " + s1.isHonors());
    System.out.println("s2 honors: " + s2.isHonors());
    System.out.println("s3 honors: " + s3.isHonors());
    System.out.println("s4 honors: " + s4.isHonors());
    System.out.println("s5 honors: " + s5.isHonors());

    Course course = new Course("Calculus 1", "Miss Diana", 5);
    course.addStudent(s1, 0);
    course.addStudent(s2, 1);
    course.addStudent(s3, 2);
    course.addStudent(s4, 3);
    course.addStudent(s5, 4);

    System.out.println("Average GPA: " + course.courseAverageGPA()); 

    Student[] students = {s1, s2, s3, s4, s5};

    Student top = getTopStudent(students);
    if (top != null) {
        System.out.println("Highest GPA: " + top.getName() + " (" + top.getGpa() + ")");
    }
    System.out.println("Honors count: " + countHonors(students));
    System.out.println("Total credits: " + totalCredits(students));
    }
}