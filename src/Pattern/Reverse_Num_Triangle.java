package Pattern;

import java.util.Scanner;

public class Reverse_Num_Triangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        for(int i=num; i>=1; i--){
            for(int j=1; j<=i; j++){
                System.out.print(j + " ");
            }
            System.out.println();
        }

//        for(int i=0; i<=num; i++){
//            for(int j=1; j<num-i+1; j++){
//                System.out.print(j + " ");
//            }
//            System.out.println();
//        }
    }
}
