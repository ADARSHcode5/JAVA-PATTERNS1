package SET1;
import java.util.Scanner;
public class pattern6 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i;
        int j;
        System.out.print("enter number of rows&columns:");
        int m = sc.nextInt();
        for (i = 1; i <= m; i++) {
            for (j = 1; j <= i; j++) {
                System.out.print((char) (j+64) + "  ");
            }
            System.out.println();
        }

    }
}
