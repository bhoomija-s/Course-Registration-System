import java.io.Serializable;

public class Course implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private int id;
    private String name;
    private int credits;
    private String instructor;
    private int capacity;
    private int enrolled;

    public Course(int id, String name, int credits, String instructor, int capacity) {
        this.id = id;
        this.name = name;
        this.credits = credits;
        this.instructor = instructor;
        this.capacity = capacity;
        this.enrolled = 0;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getCredits() { return credits; }
    public String getInstructor() { return instructor; }
    public int getCapacity() { return capacity; }
    public int getEnrolled() { return enrolled; }

    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setCredits(int credits) { this.credits = credits; }
    public void setInstructor(String instructor) { this.instructor = instructor; }
    public void setCapacity(int capacity) { this.capacity = capacity; }
    public void setEnrolled(int enrolled) { this.enrolled = enrolled; }

    public boolean hasAvailableSeats() { return enrolled < capacity; }

    public boolean registerStudent() {
        if (hasAvailableSeats()) {
            enrolled++;
            return true;
        }
        return false;
    }

    public boolean dropStudent() {
        if (enrolled > 0) {
            enrolled--;
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return String.format("%-5d | %-20s | %-8d | %-15s | %-8d | %-8d",
                id, name, credits, instructor, capacity, enrolled);
    }
}