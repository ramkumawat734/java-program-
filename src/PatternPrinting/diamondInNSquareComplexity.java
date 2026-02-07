package PatternPrinting;

public class diamondInNSquareComplexity {
    public  static  void print(int n){
        int m = n;

        for (int i =1; i<=n; i++){
            for (int j =1; j<=n; j++){
                if (j>=m){
                    System.out.print("*"+" ");
                }
                else System.out.print(" ");
            }
            --m;
            System.out.println();
        }

         int p =0;
        for (int i=1; i<=n; i++){
            for (int j =1; j<=n; j++){
                if (j<=p){
                    System.out.print(" ");
                }
                else System.out.print("*"+" ");
            }
            ++p;
            System.out.println();
        }

    }

    public static void main(String[] args) {
        print(3);
    }
}
