package PatternPrinting;


public class third {
    public static void main(String[] args) {
        int n = 10;
        int sum = 2;
        int j = 2;
        for(int i =1; i<n; i++){
            sum = sum*j+1;
            ++j;
        }
        System.out.println(sum);
        n=5;
        int  s =n*(n+1)*(n+2)/6;
        System.out.println("s:"+s);

//        for (int i = 1; i<=n; i++){
//            for (int j =1; j<=i; j++){
//                System.out.print("*"+" ");
//            }
//            System.out.println();
//        }
//
//        for (int i = n; i>=1; i--){
//            for (int j =1; j<=i; j++){
//                System.out.print("*"+" ");
//            }
//            System.out.println();
//        }

    }
}
