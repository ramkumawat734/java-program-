package recursion;

import java.util.Scanner;

public class sumOfOddNumber {
    public  static int  oddSum(int a , int b){

        if (a%2==0)a=a+1;
        if (b%2==0)b=b-1;
        if (a==b)return a;
        return a+oddSum(a+2,b);

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner( System.in);
        int  a = sc.nextInt();
        int b = sc.nextInt();
        int sum =0;
        System.out.println(oddSum(a,b));
    }
}
