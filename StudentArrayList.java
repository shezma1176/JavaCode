import java.util.ArrayList;

class Student {
    int id;
    String name;
    int age;
    double marks;

    // Constructor
    Student(int id, String name, int age, double marks) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.marks = marks;
    }

    // Display student information
    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Marks: " + marks);
        System.out.println("----------------------");
    }
}

class StudentArrayList {
    public static void main(String[] args) {

        // Creating an ArrayList
        ArrayList<Student> students = new ArrayList<>();

        // Adding student records
        students.add(new Student(101, "Rahim", 20, 85.5));
        students.add(new Student(102, "Karim", 21, 90.0));
        students.add(new Student(103, "Sakib", 19, 78.5));
        students.add(new Student(104, "Nusrat", 20, 88.0));

        // Display all students
        System.out.println("===== Student Information =====");
        for (Student s : students) {
            s.display();
        }

        // Display total number of students
        System.out.println("Total Students: " + students.size());

        // Access a student using index
        System.out.println("\nStudent at index 1:");
        students.get(1).display();

        // Update student information
        students.get(0).name = "ABC";

        // Remove a student
        students.remove(2);

        // Display updated student list
        System.out.println("\n===== Updated Student List =====");
        for (Student s : students) {
            s.display();
        }

        // Check if the list is empty
        System.out.println("Is the list empty? " + students.isEmpty());

        // Clear all student records
        students.clear();

        System.out.println("After clearing, total students: "
                + students.size());
    }
}
