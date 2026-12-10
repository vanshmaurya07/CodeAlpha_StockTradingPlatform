import java.util.ArrayList;
import java.util.Scanner;

class Student {
    String name;
    double score;

    Student(String name, double score) {
        this.name = name;
        this.score = score;
    }
}

public class StudentGradeTracker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        System.out.println("=== Student Grade Tracker ===");
        while (true) {
            System.out.print("\nEnter student name (or type 'done' to finish): ");
            String name = scanner.nextLine().trim();
            if (name.equalsIgnoreCase("done")) {
                break;
            }

            System.out.print("Enter score for " + name + ": ");
            try {
                double score = Double.parseDouble(scanner.nextLine().trim());
                if (score < 0 || score > 100) {
                    System.out.println("Please enter a valid score between 0 and 100.");
                    continue;
                }
                students.add(new Student(name, score));
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a numeric score.");
            }
        }

        if (students.isEmpty()) {
            System.out.println("No student data entered.");
            scanner.close();
            return;
        }

        double total = 0;
        Student highest = students.get(0);
        Student lowest = students.get(0);

        for (Student s : students) {
            total += s.score;
            if (s.score > highest.score) {
                highest = s;
            }
            if (s.score < lowest.score) {
                lowest = s;
            }
        }

        double average = total / students.size();

        // Summary Report
        System.out.println("\n========= SUMMARY REPORT =========");
        System.out.printf("%-20s | %s%n", "Student Name", "Score");
        System.out.println("----------------------------------");
        for (Student s : students) {
            System.out.printf("%-20s | %.2f%n", s.name, s.score);
        }
        System.out.println("----------------------------------");
        System.out.printf("Total Students : %d%n", students.size());
        System.out.printf("Average Score  : %.2f%n", average);
        System.out.printf("Highest Score  : %.2f (%s)%n", highest.score, highest.name);
        System.out.printf("Lowest Score   : %.2f (%s)%n", lowest.score, lowest.name);
        System.out.println("==================================");

        scanner.close();
    }
}
