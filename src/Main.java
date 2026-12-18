public class Main {
    public static void main(String[] args) {
        // Create and test student records
        HealthRecord student1 = new HealthRecord(120);
        HealthRecord student2 = new HealthRecord(55);
        HealthRecord student3 = new HealthRecord(280);

        // Display individual records
        System.out.println(student1.getDetails()); // Expected: 120
        System.out.println(student2.getDetails()); // Expected: 55
        System.out.println(student3.getDetails()); // Expected: 165 (default, as 280 is invalid)

        // Display class statistics
        // Expected: count=3, tallest=165, shortest=55, average=(120+55+165)/3=113.33
        HealthRecord.displayClassDetails();

        // Use the setter: invalid value (10) falls back to default 165
        student2.setHeight(10);
        System.out.println(student2.getDetails()); // Expected: 165
    }
}
