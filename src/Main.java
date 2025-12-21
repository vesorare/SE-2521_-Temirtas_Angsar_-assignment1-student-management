package src;
public class Main {

    public static Student getTopStudent(Student[] arr) {
        Student top = arr[0];
        for (Student s : arr) {
            if (s.get_gpa() > top.get_gpa()) {
                top = s;
            }
        }
        return top;
    }

    public static int countHonors(Student[] arr) {
        int count = 0;
        for (Student s : arr) {
            if (s.is_honors()) {
                count++;
            }
        }
        return count;
    }

    public static int totalCredits(Student[] arr) {
        int total = 0;
        for (Student s : arr) {
            total += s.get_credits();
        }
        return total;
    }

    public static void main(String[] args) {
        Student s1 = new Student("Alice Brown", 001, "CS");
        Student s2 = new Student("Bob Smith", 002, "IT");
        Student s3 = new Student("Carol White", 003, "SE");
        Student s4 = new Student("David Lee", 004, "CS");
        Student s5 = new Student("Emma Green", 005, "DS");

        s1.set_gpa(3.8); s1.add_credits(90);
        s2.set_gpa(3.2); s2.add_credits(75);
        s3.set_gpa(3.9); s3.add_credits(100);
        s4.set_gpa(2.9); s4.add_credits(60);
        s5.set_gpa(3.6); s5.add_credits(85);

        Student[] students = {s1, s2, s3, s4, s5};

        for (Student s : students) {
            System.out.print(s.to_string(s) + "\n\n");
        }

        Course course = new Course("Object-Oriented Programming", "Dr. Johnson", 5);
        for (int i = 0; i < students.length; i++) {
            course.add_student(students[i], i);
        }

        System.out.println("\nCourse Avg GPA: " + course.course_average_gpa());
        System.out.println("Highest Credit Student: " + course.highest_credit_student().get_name());

        System.out.println("\nTop GPA Student: " + getTopStudent(students).get_name());
        System.out.println("Honors Students: " + countHonors(students));
        System.out.println("Total Credits: " + totalCredits(students));
    }
}