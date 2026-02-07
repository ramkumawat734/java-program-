package DynamicProgramming;

public class Fibbonaccy {




    public  static  int fibo(int n){

       int num[] = new int[n+1];
       return calculate(n,num);
    }

    public static int calculate(int n, int[] num) {

        if (n<=1)return n;
        if (num[n]!=0)return num[n];
        return num[n]= calculate(n-1,num)+calculate(n-2,num);

    }

    public static void main(String[] args) {
        System.out.println(fibo(4));
    }
}
