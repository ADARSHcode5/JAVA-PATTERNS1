package SET1;
import java.util.Scanner;
public class pattern14 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i;
        int j;
        System.out.print("enter number of rows&columns:");
        int m = sc.nextInt();
        for (i = 1; i <= m; i++) {
            for (j = 1; j <= m; j++) {
                if((i+j)>m)System.out.print("x"+" ");
                else System.out.print(" "+" ");
            }
            System.out.println();
        }
    }
}
