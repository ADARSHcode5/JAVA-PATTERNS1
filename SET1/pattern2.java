package SET1;
import java.util.Scanner;
public class pattern2 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i;
        int j;
        System.out.print("enter number of rows:");
        int m = sc.nextInt();
        System.out.print("enter number of columns:");
        int n = sc.nextInt();
        for (i = 1; i <= m; i++) {
            for (j = 1; j <= n; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }
}