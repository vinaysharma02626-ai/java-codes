public class SimpleDemo {
    public static void main(String[] args) {
        // 1. DATA TYPES & VARIABLES
        int age = 22;
        double price = 599.50;
        char grade = 'A';
        boolean isStudent = true;
        String name = "Rahul Sharma";
        
        System.out.println("Name: " + name + ", Age: " + age);
        
        // 2. OPERATORS & PRECEDENCE
        int a = 10, b = 3;
        int result = a + b * 2;  // * first, then + (result = 16)
        System.out.println("10 + 3 * 2 = " + result);
        
        // 3. DECISION STATEMENTS (if-else)
        if (age >= 18) {
            System.out.println(name + " can vote");
        } else {
            System.out.println(name + " cannot vote");
        }
        
        // 4. SWITCH STATEMENT
        int day = 1;
        switch (day) {
            case 1: System.out.println("Somvar (Monday)"); break;
            case 2: System.out.println("Mangalvar (Tuesday)"); break;
            default: System.out.println("Weekend");
        }
        
        // 5. ARRAYS
        int[] marks = {85, 92, 78, 95};
        System.out.print("Rahul's Marks: ");
        for (int i = 0; i < 4; i++) {
            System.out.print(marks[i] + " ");
        }
        System.out.println();
        
        // 6. ITERATION STATEMENTS
        System.out.print("Counting 1-3: ");
        for (int i = 1; i <= 3; i++) {
            System.out.print(i + " ");
        }
        System.out.println();
        
        // 7. JUMP STATEMENTS (break & continue)
        System.out.print("Numbers 0-5 (skip 2, stop at 4): ");
        for (int i = 0; i <= 5; i++) {
            if (i == 2) continue;    // skip 2
            if (i == 4) break;       // stop at 4
            System.out.print(i + " ");
        }
        System.out.println();
        
        // 8. RETURN (demonstrated by method)
        int maxMark = findMax(marks);
        System.out.println("Rahul's highest mark: " + maxMark);
    }
    
    // Simple method showing RETURN
    static int findMax(int[] arr) {
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;  // returns highest value
    }
}
