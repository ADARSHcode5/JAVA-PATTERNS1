package SET1;

public class pattern13 {
    public static void main(String[] args) {
        int n = 7; // size of the pattern (odd number works best)

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                // Print star when row index == column index OR row + column == n - 1
                if (i == j || i + j == n - 1) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println(); // move to next line
        }
    }
}
