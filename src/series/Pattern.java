package series;

import java.util.Arrays;

public class Pattern {
    public static void main(String[] args) {

        int n = 4;

        for (int i =n; i>=1; i--){
            int m = n;
            for (int j =1; j<=(n*i); j++) {
                if (j % i == 0) {
                    System.out.print(m + " ");
                    m--;
                } else System.out.print(m + " ");
            }
            System.out.println();
        }
    }
}
