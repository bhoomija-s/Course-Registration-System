import java.util.*;
import java.io.*;

public class CourseRegistrationSystem {
    private static ArrayList<Course> courses = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);
    private static int nextId = 1;
    private static final String DATA_FILE = "courses.dat";

    public static void main(String[] args) {
        loadFromFile();  // load existing data if any

        while (true) {
            displayMenu();
            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    addCourse();
                    break;
                case 2:
                    viewAllCourses();
                    break;
                case 3:
                    updateCourse();
                    break;
                case 4:
                    deleteCourse();
                    break;
                case 5:
                    searchCourse();
                    break;
                case 6:
                    sortCourses();
                    break;
                case 7:
                    registerStudent();
                    break;
                case 8:
                    System.out.println("Exiting... Saving data...");
                    saveToFile();
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice. Please enter 1-8.");
            }
        }
    }

    private static void displayMenu() {
        System.out.println("\n===== COURSE REGISTRATION SYSTEM =====");
        System.out.println("1. Add Course (Create)");
        System.out.println("2. View All Courses (Read)");
        System.out.println("3. Update Course (Update)");
        System.out.println("4. Delete Course (Delete)");
        System.out.println("5. Search Course by Name");
        System.out.println("6. Sort Courses by Credits");
        System.out.println("7. Register Student to a Course");
        System.out.println("8. Exit");
        System.out.println("======================================");
    }

    // ---------- CREATE ----------
    private static void addCourse() {
        System.out.println("\n--- Add New Course ---");
        System.out.print("Course Name: ");
        String name = scanner.nextLine();
        int credits = getIntInput("Credits (e.g., 3): ");
        System.out.print("Instructor Name: ");
        String instructor = scanner.nextLine();
        int capacity = getIntInput("Maximum Capacity: ");

        Course newCourse = new Course(nextId++, name, credits, instructor, capacity);
        courses.add(newCourse);
        System.out.println("✅ Course added successfully! ID: " + newCourse.getId());
    }

    // ---------- READ ----------
    private static void viewAllCourses() {
        if (courses.isEmpty()) {
            System.out.println("📭 No courses available.");
            return;
        }
        System.out.println("\n--- All Courses ---");
        System.out.printf("%-5s | %-20s | %-8s | %-15s | %-8s | %-8s\n",
                "ID", "Name", "Credits", "Instructor", "Capacity", "Enrolled");
        System.out.println("---------------------------------------------------------------");
        for (Course c : courses) {
            System.out.println(c);
        }
    }

    // ---------- UPDATE ----------
    private static void updateCourse() {
        if (courses.isEmpty()) {
            System.out.println("No courses to update.");
            return;
        }
        int id = getIntInput("Enter Course ID to update: ");
        Course course = findCourseById(id);
        if (course == null) {
            System.out.println("❌ Course not found!");
            return;
        }

        System.out.println("Updating course: " + course.getName());
        System.out.print("New Name (Enter to keep '" + course.getName() + "'): ");
        String name = scanner.nextLine();
        if (!name.trim().isEmpty()) course.setName(name);

        int credits = getIntInput("New Credits (0 to keep " + course.getCredits() + "): ");
        if (credits > 0) course.setCredits(credits);

        System.out.print("New Instructor (Enter to keep '" + course.getInstructor() + "'): ");
        String instructor = scanner.nextLine();
        if (!instructor.trim().isEmpty()) course.setInstructor(instructor);

        int capacity = getIntInput("New Capacity (0 to keep " + course.getCapacity() + "): ");
        if (capacity > 0) course.setCapacity(capacity);

        System.out.println("✅ Course updated successfully!");
    }

    // ---------- DELETE ----------
    private static void deleteCourse() {
        if (courses.isEmpty()) {
            System.out.println("No courses to delete.");
            return;
        }
        int id = getIntInput("Enter Course ID to delete: ");
        Course course = findCourseById(id);
        if (course == null) {
            System.out.println("❌ Course not found!");
            return;
        }
        courses.remove(course);
        System.out.println("✅ Course '" + course.getName() + "' deleted.");
    }

    // ---------- SEARCH (Bonus) ----------
    private static void searchCourse() {
        if (courses.isEmpty()) {
            System.out.println("No courses to search.");
            return;
        }
        System.out.print("Enter course name (or keyword): ");
        String keyword = scanner.nextLine().toLowerCase();
        boolean found = false;
        System.out.println("\n--- Search Results ---");
        for (Course c : courses) {
            if (c.getName().toLowerCase().contains(keyword)) {
                System.out.println(c);
                found = true;
            }
        }
        if (!found) System.out.println("No matching courses found.");
    }

    // ---------- SORT (Bonus) ----------
    private static void sortCourses() {
        if (courses.size() < 2) {
            System.out.println("Need at least 2 courses to sort.");
            return;
        }
        // Sort by credits (ascending)
        Collections.sort(courses, Comparator.comparingInt(Course::getCredits));
        System.out.println("✅ Courses sorted by credits (lowest to highest).");
        viewAllCourses();
    }

    // ---------- REGISTER STUDENT (Bonus / Extra CRUD) ----------
    private static void registerStudent() {
        if (courses.isEmpty()) {
            System.out.println("No courses available for registration.");
            return;
        }
        viewAllCourses();
        int id = getIntInput("Enter Course ID to register for: ");
        Course course = findCourseById(id);
        if (course == null) {
            System.out.println("❌ Course not found.");
            return;
        }
        if (course.registerStudent()) {
            System.out.println("🎉 Successfully registered! Enrolled: " + course.getEnrolled() + "/" + course.getCapacity());
        } else {
            System.out.println("❌ Registration failed! Course is full.");
        }
    }

    // ---------- HELPER METHODS ----------
    private static Course findCourseById(int id) {
        for (Course c : courses) {
            if (c.getId() == id) return c;
        }
        return null;
    }

    private static int getIntInput(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Please enter a number.");
            scanner.next();
            System.out.print(prompt);
        }
        int value = scanner.nextInt();
        scanner.nextLine(); // consume newline
        return value;
    }

    // ---------- FILE HANDLING (Bonus) ----------
    @SuppressWarnings("unchecked")
    private static void loadFromFile() {
        File file = new File(DATA_FILE);
        if (!file.exists()) return;

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            courses = (ArrayList<Course>) ois.readObject();
            // Recalculate nextId
            for (Course c : courses) {
                if (c.getId() >= nextId) nextId = c.getId() + 1;
            }
            System.out.println("📂 Data loaded from " + DATA_FILE);
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("⚠️ Could not load previous data. Starting fresh.");
        }
    }

    private static void saveToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {
            oos.writeObject(courses);
            System.out.println("💾 Data saved to " + DATA_FILE);
        } catch (IOException e) {
            System.out.println("❌ Error saving data: " + e.getMessage());
        }
    }
}