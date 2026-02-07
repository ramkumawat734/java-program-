package recursion;

public class printNtimeSUm {

     public  static  int sum(int n){

         int sum = 0;
         int count =1;
         int s =1;

         // 1 +  2*3 + 4*5*6

         for (int i = 1; i<=n; i++){
                s= 1;
             for (int j =1; j<=i; j++){
                 s = s*count;
                 count++;
             }
             sum = sum+s;
         }
         return sum;
     }

    public static void main(String[] args) {

         int n = 3;
        System.out.println(sum(n));
    }
}
