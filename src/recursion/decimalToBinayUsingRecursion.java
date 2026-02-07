package recursion;

public class decimalToBinayUsingRecursion {
    public  static  int dToB(int n , int ans){

        if (n==1)return 1;
        return 10*dToB(n/2,ans=n%2)+ans;
    }
   public  static  void  a(int x){
        x = x+1;
   }
    public static void main(String[] args) {

        int n = 20;
        System.out.println(n);
        a(n);
        System.out.println(n);
//        int ans  =0;
//        System.out.print(dToB(n,ans));

    }
}
