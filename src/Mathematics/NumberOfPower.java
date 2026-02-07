package Mathematics;

import java.util.Arrays;

public class NumberOfPower {

    public static int reverseExponentiation(int n) {

       String s  = Integer.toString(n);
       StringBuilder sb  = new StringBuilder(s);
       int num = Integer.parseInt(sb.reverse().toString());

        int res = (int) Math.pow(n,num);
      return  res;
    }
    public static void main(String[] args) {
//        int n = 2;
//        System.out.println(reverseExponentiation(n));

        int num1[]  = {1,2,3};

         int num2[]  = {1,2,3};

         if (Arrays.equals(num1, num2)) System.out.println(true);


    }
}
