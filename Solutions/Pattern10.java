public class Pattern10 {
    public static void main(String[] args) {
        int n = 5;
        printPattern(n);
    }

    public static void printPattern(int n) {
        for (int i = 1; i <= n; i++) {
            // leading spaces to center the row
            for (int s = 1; s <= n - i; s++) {
                System.out.print(" ");
            }
            // stars with spaces
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
