public class NumberPattern {
    public static void main(String[] args) {
        int num = 2;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j <= i; j++) {
                System.out.print(num + " ");
                num += 3;
            }
            System.out.println();
        }
    }
}
