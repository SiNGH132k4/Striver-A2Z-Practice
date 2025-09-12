package Pattern;

import java.util.Scanner;

public class Triangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        for (int j = 0; j < num; j++) {
            for (int k = 0; k <= j; k++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
