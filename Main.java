import java.util.*;

class StudentNotFoundException extends Exception {
    public StudentNotFoundException(String msg) {
        super(msg);
    }
}

class Loader implements Runnable {
    public void run() {
        try {
            for (int i = 0; i < 5; i++) {
                System.out.print(".");
                Thread.sleep(300);
            }
            System.out.println();
        } catch (Exception e) {}
    }
}

interface RecordActions {
    void addStudent();
    void displayStudent(int roll) throws StudentNotFoundException;
}

class Student {
    Integer roll;
    String name;
    String email;
    String course;
    Double marks;

    Student(Integer roll, String name, String email, String course, Double marks) {
        this.roll = roll;
        this.name = name;
        this.email = email;
        this.course = course;
        this.marks = marks;
    }

    String grade() {
        double m = marks;
        if (m >= 90) return "A";
        else if (m >= 75) return "B";
        else if (m >= 60) return "C";
        else return "D";
    }
}

class StudentManager implements RecordActions {
    Map<Integer, Student> db = new HashMap<>();
    Scanner sc = new Scanner(System.in);

    public void addStudent() {
        try {
            Integer roll = Integer.valueOf(sc.nextLine());
            String name = sc.nextLine();
            String email = sc.nextLine();
            String course = sc.nextLine();
            Double marks = Double.valueOf(sc.nextLine());
            if (name.isEmpty() || email.isEmpty() || course.isEmpty() || marks < 0 || marks > 100)
                throw new RuntimeException();
            Thread t = new Thread(new Loader());
            System.out.print("Loading");
            t.start();
            t.join();
            db.put(roll, new Student(roll, name, email, course, marks));
        } catch (Exception e) {
            System.out.println("Invalid input");
        }
    }

    public void displayStudent(int roll) throws StudentNotFoundException {
        if (!db.containsKey(roll)) throw new StudentNotFoundException("Student not found");
        Student s = db.get(roll);
        System.out.println("Roll No: " + s.roll);
        System.out.println("Name: " + s.name);
        System.out.println("Email: " + s.email);
        System.out.println("Course: " + s.course);
        System.out.println("Marks: " + s.marks);
        System.out.println("Grade: " + s.grade());
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentManager sm = new StudentManager();
        try {
            System.out.println("Enter Roll No (Integer):");
            System.out.println("Enter Name:");
            System.out.println("Enter Email:");
            System.out.println("Enter Course:");
            System.out.println("Enter Marks:");
            sm.addStudent();
            System.out.println("Enter Roll No to view:");
            int roll = Integer.valueOf(sc.nextLine());
            sm.displayStudent(roll);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("Program execution completed.");
        }
    }
}
