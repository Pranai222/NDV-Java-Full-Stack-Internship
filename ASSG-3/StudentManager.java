import java.util.*;

public class StudentManager {
    private Map<String, Student> studentMap = new HashMap<>();

    public boolean addStudent(Student student) {
        if (studentMap.containsKey(student.getStudentId())) {
            System.out.println("❌ Student ID already exists!");
            return false;
        }
        studentMap.put(student.getStudentId(), student);
        System.out.println("✅ Student added.");
        return true;
    }

    public void viewAllStudents() {
        if (studentMap.isEmpty()) {
            System.out.println("⚠️ No student records found.");
            return;
        }
        studentMap.values().forEach(System.out::println);
    }

    public boolean updateStudent(String id, Scanner scanner) {
        if (!studentMap.containsKey(id)) {
            System.out.println("❌ Student not found.");
            return false;
        }
        Student student = studentMap.get(id);

        System.out.print("Enter new name: ");
        student.setName(scanner.nextLine());

        System.out.print("Enter new branch: ");
        student.setBranch(scanner.nextLine());

        System.out.print("Enter new year: ");
        student.setYear(scanner.nextInt());

        System.out.print("Enter new marks: ");
        student.setMarks(scanner.nextDouble());
        scanner.nextLine(); // consume leftover newline

        System.out.println("✅ Student updated.");
        return true;
    }

    public boolean deleteStudent(String id) {
        if (studentMap.remove(id) != null) {
            System.out.println("✅ Student deleted.");
            return true;
        } else {
            System.out.println("❌ Student not found.");
            return false;
        }
    }

    public void searchById(String id) {
        Student student = studentMap.get(id);
        if (student != null) {
            System.out.println(student);
        } else {
            System.out.println("❌ Student not found.");
        }
    }

    public void searchByName(String name) {
        boolean found = false;
        for (Student s : studentMap.values()) {
            if (s.getName().equalsIgnoreCase(name)) {
                System.out.println(s);
                found = true;
            }
        }
        if (!found) {
            System.out.println("❌ No student with that name found.");
        }
    }

    public void showStatistics() {
        if (studentMap.isEmpty()) {
            System.out.println("⚠️ No data to analyze.");
            return;
        }

        double total = 0;
        double max = Double.MIN_VALUE;
        Student topStudent = null;

        for (Student s : studentMap.values()) {
            total += s.getMarks();
            if (s.getMarks() > max) {
                max = s.getMarks();
                topStudent = s;
            }
        }

        double average = total / studentMap.size();
        System.out.printf("📊 Average Marks: %.2f%n", average);
        System.out.println("🏆 Top Scorer: " + topStudent);
    }
}
