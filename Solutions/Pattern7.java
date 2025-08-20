public class Pattern7 {
    public static void main(String[] args) {
        int n = 5;
        printPattern(n);
    }
    public static void printPattern(int n) {
        for (int i = n; i >0; i--) {
            for(int j = 1; j <= n - i; j++) {
                System.out.print("  ");
            }
            for(int j=1; j<= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
