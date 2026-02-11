public class ArrayDemo {
    public static void main(String[] args) {
        String studentName = "Ankit Kumar";
        
        // 1. ARRAY DECLARATION & INITIALIZATION
        int[] marks = {85, 92, 78, 95, 88};  // 5 students marks
        String[] subjects = {"Maths", "Science", "English", "Hindi", "SST"};
        
        System.out.println("=== Ankit Kumar's Subject Marks ===");
        
        // 2. ACCESS ARRAY ELEMENTS (using index)
        System.out.println("Maths mark: " + marks[0]);      // index 0
        System.out.println("Science mark: " + marks[1]);    // index 1
        System.out.println("Total subjects: " + subjects.length);
        
        // 3. LOOP THROUGH ARRAY (for loop)
        System.out.println("\n=== All Marks ===");
        for (int i = 0; i < marks.length; i++) {
            System.out.println(subjects[i] + ": " + marks[i]);
        }
        
        // 4. FIND TOTAL & AVERAGE
        int total = 0;
        for (int i = 0; i < marks.length; i++) {
            total = total + marks[i];
        }
        double average = total / 5.0;
        System.out.println("\nTotal: " + total);
        System.out.println("Average: " + average);
        
        // 5. FIND HIGHEST MARK
        int highest = marks[0];
        for (int i = 1; i < marks.length; i++) {
            if (marks[i] > highest) {
                highest = marks[i];
            }
        }
        System.out.println("Highest mark: " + highest);
    }
}
