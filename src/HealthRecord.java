//Mr.Piyarat Thammachaisu 680610769
public class HealthRecord {
    // Instance variable: private field, each object (instance) has its own value
    private int height;

    // Static final fields (~= constants): initialized at class initialization, cannot be changed later
    // Permitted range to deal with invalid input
    private static final int MIN_PERMITED_HEIGHT = 30;
    private static final int MAX_PERMITED_HEIGHT = 270;
    private static final int DEFAULT_HEIGHT = 165;

    // Static fields (class variables): belong to the class, not to any individual object
    // Store max/min height of ALL students
    private static int tallestHeight = MIN_PERMITED_HEIGHT;
    private static int shortestHeight = MAX_PERMITED_HEIGHT;

    // Lab 4.2: static fields for average height tracking
    private static int counter = 0;          // count number of objects
    private static double averageHeight;     // track average height (double keeps precision)

    // Constructor: calls the setter so the new value is validated on instance creation,
    // then increments counter (setHeight uses the count BEFORE this student is added)
    public HealthRecord(int height) {
        this.setHeight(height);
        counter++;
    }

    // Getter: simply returns the field value
    public int getHeight() {
        return height;
    }

    // Setter: sets the field value (new values introduced -> validation needed)
    public void setHeight(int height) {
        // Validate height is within permitted range, otherwise use default
        if (height >= MIN_PERMITED_HEIGHT && height <= MAX_PERMITED_HEIGHT)
            this.height = height;
        else
            this.height = DEFAULT_HEIGHT;

        // Update tallest and shortest heights (instance method can access static fields)
        if (this.height > tallestHeight)
            tallestHeight = this.height;

        if (this.height < shortestHeight)
            shortestHeight = this.height;

        // Update average using: y' = (y*n + x)/(n+1)
        // y = current average, n = current count, x = new (validated) height
        // First student (n = 0): formula gives y' = x
        averageHeight = (averageHeight * counter + this.height) / (counter + 1);
    }

    // Static method (class method): accessed by class name -> HealthRecord.getTallestHeight()
    public static int getTallestHeight(){
        return tallestHeight;
    }

    // Static method (class method): accessed by class name -> HealthRecord.getShortestHeight()
    public static int getShortestHeight(){
        return shortestHeight;
    }

    // Static getter for average height of all students
    public static double getAverageHeight() {
        return averageHeight;
    }

    // Static getter for number of students created
    public static int getCounter() {
        return counter;
    }

    // Instance method: display this student's details
    public String getDetails() {
        return "Height (cm): " + getHeight();
    }

    // Static method can only refer to static members (no knowledge of each instance)
    public static String getClassDetails() {
        return "Number of students: " + getCounter() + "\n" +
                "The tallest height (cm): " + getTallestHeight() + "\n" +
                "The shortest height (cm): " + getShortestHeight() + "\n" +
                String.format("The average height (cm): %.2f", getAverageHeight());
    }

    // Display class details including average height
    public static void displayClassDetails() {
        System.out.println(getClassDetails());
    }

}
