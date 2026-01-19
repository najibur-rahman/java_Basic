package problem_2;

public class jav {
    public static void main(String [] args) {
        int n = 3;
        int num = 5;
        for (int i = 1; i <= n; i++) {
            for (int j = n - i; j >= 1; j--) {
                System.out.print("  ");

            }
            for (int k = 1; k <= 2 * i - 1; k++) {
                System.out.print(num+" ");
            }
            System.out.println();
            num += 2;
        }
    }
}
