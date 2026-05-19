import java.io.*;
import java.util.*;

// This class manages all course data: storage, CRUD, search, sort
public class CourseManager {
    private ArrayList<Course> courses;  // Stores all courses
    private int nextId;                 // Auto-increment for new course IDs
    private static final String DATA_FILE = "courses.dat";  // File for saving data

    // Constructor: loads existing data from file
    public CourseManager() {
        courses = new ArrayList<>();
        nextId = 1;
        loadFromFile();
    }

    // Returns a copy of all courses for display
    public ArrayList<Course> getAllCourses() {
        return new ArrayList<>(courses);
    }

    // CREATE: adds a new course and saves to file
    public void addCourse(String name, int credits, String instructor, int capacity) {
        Course newCourse = new Course(nextId++, name, credits, instructor, capacity);
        courses.add(newCourse);
        saveToFile();
    }

    // UPDATE: modifies course details (pass 0 or empty to keep unchanged)
    public boolean updateCourse(int id, String name, int credits, String instructor, int capacity) {
        Course course = findCourseById(id);
        if (course == null) return false;
        if (name != null && !name.trim().isEmpty()) course.setName(name);
        if (credits > 0) course.setCredits(credits);
        if (instructor != null && !instructor.trim().isEmpty()) course.setInstructor(instructor);
        if (capacity > 0) course.setCapacity(capacity);
        saveToFile();
        return true;
    }

    // DELETE: removes a course by ID
    public boolean deleteCourse(int id) {
        Course course = findCourseById(id);
        if (course == null) return false;
        courses.remove(course);
        saveToFile();
        return true;
    }

    // REGISTER: increases enrolled count if seats available
    public boolean registerStudent(int id) {
        Course course = findCourseById(id);
        if (course == null) return false;
        boolean success = course.registerStudent();
        if (success) saveToFile();
        return success;
    }

    // DROP: decreases enrolled count
    public boolean dropStudent(int id) {
        Course course = findCourseById(id);
        if (course == null) return false;
        boolean success = course.dropStudent();
        if (success) saveToFile();
        return success;
    }

    // SEARCH: returns courses whose name contains keyword (case-insensitive)
    public List<Course> searchCourses(String keyword) {
        List<Course> result = new ArrayList<>();
        String lowerKeyword = keyword.toLowerCase();
        for (Course c : courses) {
            if (c.getName().toLowerCase().contains(lowerKeyword)) {
                result.add(c);
            }
        }
        return result;
    }

    // SORT: sorts courses by credits (ascending)
    public void sortCoursesByCredits() {
        Collections.sort(courses, Comparator.comparingInt(Course::getCredits));
        saveToFile();
    }

    // Helper: find course by ID
    private Course findCourseById(int id) {
        for (Course c : courses) {
            if (c.getId() == id) return c;
        }
        return null;
    }

    // Load data from file using serialization
    @SuppressWarnings("unchecked")
    private void loadFromFile() {
        File file = new File(DATA_FILE);
        if (!file.exists()) return;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            courses = (ArrayList<Course>) ois.readObject();
            for (Course c : courses) {
                if (c.getId() >= nextId) nextId = c.getId() + 1;
            }
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Could not load data: " + e.getMessage());
        }
    }

    // Save data to file
    private void saveToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {
            oos.writeObject(courses);
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }
}