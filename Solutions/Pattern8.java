public class Pattern8 {
    public static void main(String[] args) {
        int n = 5;
        printPattern(n);
    }
    public static void printPattern(int n) {
        for (int i = 1; i <= n; i++) {
            for(int j = 1; j <= n - i; j++) { //  for spaces
                System.out.print("  ");
            }
            for(int j=1; j<= i; j++) {        // for first half of stars
                System.out.print("* ");
            }
            for(int j = 1; j <= i-1; j++) {   // for second half of stars
                System.out.print("* ");
            }
            System.out.println();
        }
        
    }
}
