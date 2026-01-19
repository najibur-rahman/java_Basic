public class NumberPattern {
    public static void main(String[] args) {
        int num = 2; // Starting number

        // Outer loop for the rows
        for (int i = 0; i < 3; i++) {
            // Inner loop for numbers in each row
            for (int j = 0; j <= i; j++) {
                System.out.print(num + " ");
                num += 3; // Increment the number by 3
            }
            System.out.println(); // Move to the next line after each row
        }
    }
}
