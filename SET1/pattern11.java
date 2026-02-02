package SET1;
import java.util.Scanner;
public class pattern11 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i;
        int j;
        System.out.print("enter number of rows&columns:");
        int m = sc.nextInt();
        int mid = (m/2)+1;
        for (i = 1; i <= m; i++) {
            for (j = 1; j <= m; j++) {

                if(i==mid || j==mid){
                    System.out.print("*"+" ");
                }
                else{
                    System.out.print(" " + " ");
                }

            }
            System.out.println();
        }
    }
}
