package _2D_Array;

public class singleLoop {
    public static void main(String[] args) {
        int num[][] = {{1, 2, 3, 4},
                       {5, 6, 7, 8},
                       {2, 3, 4, 5},
                       {7, 6, 5, 4}
        };

        int n = 3;
        for (int i = 0; i < 4; i++) {
            System.out.print(num[i][i] + " ");
            System.out.print(num[i][n--] + " ");
        }

    }
}
