public class ControlDemo {
    public static void main(String[] args) {
        int marks = 85;
        String studentName = "Priya Singh";
        
        // 1. DECISION STATEMENTS (if-else)
        System.out.println("=== 1. Decision Statements ===");
        if (marks >= 90) {
            System.out.println(studentName + " got Grade A");
        } else if (marks >= 75) {
            System.out.println(studentName + " got Grade B");
        } else {
            System.out.println(studentName + " got Grade C");
        }
        
        // 2. SWITCH STATEMENT
        System.out.println("\n=== 2. Switch Statement ===");
        int day = 3;
        switch (day) {
            case 1:
                System.out.println("Somvar - School holiday");
                break;
            case 2:
                System.out.println("Mangalvar - Maths class");
                break;
            case 3:
                System.out.println("Budhvar - Science class");
                break;
            default:
                System.out.println("Weekend - Holiday!");
        }
        
        // 3. ITERATION STATEMENTS
        System.out.println("\n=== 3. Iteration Statements ===");
        
        // for loop - count table of 2
        System.out.print("Table of 2: ");
        for (int i = 1; i <= 5; i++) {
            System.out.print(2 * i + " ");
        }
        System.out.println();
        
        // while loop - count down
        System.out.print("Countdown: ");
        int count = 5;
        while (count >= 1) {
            System.out.print(count + " ");
            count--;
        }
        System.out.println();
        
        // 4. JUMP STATEMENTS (break & continue)
        System.out.println("\n=== 4. Jump Statements ===");
        System.out.print("Numbers 1-10 (skip multiples of 3, stop at 7): ");
        for (int i = 1; i <= 10; i++) {
            if (i % 3 == 0) {
                continue;  // skip multiples of 3
            }
            if (i == 7) {
                break;     // stop at 7
            }
            System.out.print(i + " ");
        }
        System.out.println();
        
        System.out.println("\n✅ All concepts demonstrated!");
    }
}
