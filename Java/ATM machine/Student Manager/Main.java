import java.util.ArrayList;
import java.util.Scanner;

class Student {
    private String name;
    private int rollNo;
    private int[] marks;

    public Student(String name, int rollNo, int[] marks) {
        this.name = name;
        this.rollNo = rollNo;
        this.marks = marks;
    }

    public int getRollNo() {
        return rollNo;
    }

    public int getTotal() {
        int total = 0;
        for (int m : marks) {
            total += m;
        }
        return total;
    }

    public double getPercentage() {
        return getTotal() / (double) marks.length;
    }

    public String getGrade() {
        double p = getPercentage();
        if (p >= 80) return "A";
        else if (p >= 60) return "B";
        else if (p >= 40) return "C";
        else return "F";
    }

    public void display() {
        System.out.printf("Roll: %d | Name: %s | Total: %d | Percentage: %.2f%% | Grade: %s%n",
                rollNo, name, getTotal(), getPercentage(), getGrade());
    }
}

public class Main {

    static int readInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    static int readMarks(Scanner sc, String prompt) {
        while (true) {
            int m = readInt(sc, prompt);
            if (m >= 0 && m <= 100) {
                return m;
            }
            System.out.println("Marks must be between 0 and 100.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();
        int choice;

        do {
            System.out.println("\n===== STUDENT MANAGER =====");
            System.out.println("1. Add student");
            System.out.println("2. View all students");
            System.out.println("3. Search by roll number");
            System.out.println("4. Show topper");
            System.out.println("5. Exit");
            choice = readInt(sc, "Enter your choice: ");

            switch (choice) {
                case 1:
                    int roll = readInt(sc, "Roll number: ");
                    boolean exists = false;
                    for (Student s : students) {
                        if (s.getRollNo() == roll) {
                            exists = true;
                            break;
                        }
                    }
                    if (exists) {
                        System.out.println("This roll number already exists.");
                        break;
                    }
                    System.out.print("Name: ");
                    String name = sc.nextLine().trim();
                    int[] marks = new int[3];
                    for (int i = 0; i < marks.length; i++) {
                        marks[i] = readMarks(sc, "Marks in subject " + (i + 1) + ": ");
                    }
                    students.add(new Student(name, roll, marks));
                    System.out.println("Student added.");
                    break;

                case 2:
                    if (students.isEmpty()) {
                        System.out.println("No students yet.");
                    } else {
                        for (Student s : students) {
                            s.display();
                        }
                    }
                    break;

                case 3:
                    int find = readInt(sc, "Enter roll number to search: ");
                    boolean found = false;
                    for (Student s : students) {
                        if (s.getRollNo() == find) {
                            s.display();
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("Student not found.");
                    }
                    break;

                case 4:
                    if (students.isEmpty()) {
                        System.out.println("No students yet.");
                    } else {
                        Student top = students.get(0);
                        for (Student s : students) {
                            if (s.getPercentage() > top.getPercentage()) {
                                top = s;
                            }
                        }
                        System.out.println("Topper:");
                        top.display();
                    }
                    break;

                case 5:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice! Enter 1 to 5.");
            }
        } while (choice != 5);

        sc.close();
    }
}