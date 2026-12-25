public class Student {
    private final int rollNumber;
    private final String name;
    private final int marks;

    public Student(int rollNumber, String name, int marks) {
        this.rollNumber = rollNumber;
        this.name = name;
        this.marks = marks;
    }

    public int getRollNumber() {
        return rollNumber;
    }

    public int getMarks() {
        return marks;
    }

    public void display() {
        System.out.printf("%-8d %-22s %d/100%n", rollNumber, name, marks);
    }
}
