package recursion;

import java.util.Scanner;

public class powerOfAtoB_using_logn {
    public  static  int print(int a, int b){
        if (b==0)return 1;
        int ans = print(a,b/2);
        if (b%2==0)return ans*ans;
        else return ans*ans*a;
    }
    public static void main(String[] args) {

//        System.out.println(print(2,216));
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the A:");
        int a = sc.nextInt();

        System.out.println("enter the B:");
        int b = sc.nextInt();

        System.out.println(print(a,b));
        System.out.println(10%2);

    }
}
