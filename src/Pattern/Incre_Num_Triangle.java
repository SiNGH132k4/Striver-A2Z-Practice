package Pattern;

import java.util.Scanner;

public class Incre_Num_Triangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        for(int i=1; i<=num; i++){
            for(int j=1; j<=i; j++){
                System.out.print(j + " ");
            }
            System.out.println();
        }

//        for (int j = 0; j < num; j++) {
//            for (int k = 0; k <= j; k++) {
//                System.out.print(k+1 + " ");
//            }
//            System.out.println();
//        }
    }
}
