package String;

import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

public class IntegerToRoman {

    public  static String intToRoman(int num) {

       HashMap <Integer,String> map = new HashMap<>();

         map.put(1000,"M");
         map.put(900,"CM");
        map.put(500,"D");
        map.put(400,"CD");
        map.put(100,"C");
        map.put(90,"XC");
        map.put(50,"L");
        map.put(40,"XL");
        map.put(10,"X");
        map.put(9,"IX");
        map.put(5,"V");
        map.put(4,"IV");
        map.put(1,"I");

        int arr[] = {1000,900,500,400,100,90,50,40,10,9,5,4,1};

        StringBuilder sb = new StringBuilder();

        if (map.containsKey(num)){
            sb.append(map.get(num));
            return sb.toString();
        }

        for (int i = 0; i<13; i++){
            int count = num/arr[i];

            if (count>=1){
                String s = map.get(arr[i]);
                for (int j =1; j<=count; j++){
                  sb.append(s);
                }
                num = num%arr[i];
            }

        }
     return sb.toString();
    }

    public static boolean isValid(String s) {

        Stack<Character> stack  = new Stack<>();

        for (int i =0; i<s.length(); i++){
            char ch = s.charAt(i);
            if (ch == '(' || ch == '{' || ch =='[') {
                stack.push(ch);
            }
            else {

                if (!stack.isEmpty()  && ch==']' && stack.peek()!='['){
                    return false;
                }
                else if (!stack.isEmpty()  && ch==')' && stack.peek()!='(')return false;

                else if (!stack.isEmpty()  && ch=='}' && stack.peek()!='{')return false;
                else{
                    if (!stack.isEmpty()){
                        stack.pop();
                    }
                }
            }

        }
      if (stack.isEmpty())return true;
      return false;
    }

    public static int trap(int[] num) {

        int[] leftMax = new int[num.length];

        int [] rightMax = new int[num.length];



        int mx = num[0];

        for(int i =1; i<num.length; i++){
            if(num[i]<mx){
                leftMax[i] = mx;
            }
            else{
                mx = num[i];
                leftMax[i] = 0;
            }
        }



        rightMax[num.length-1] = 0;

        mx = num[num.length-1];

        for(int i =num.length-2; i>=0; i--){
            if(num[i]<mx){
                rightMax[i] = mx;
            }
            else{
                mx = num[i];
                rightMax[i] = 0;
            }
        }


        int sum = 0;

        for(int i =0; i<num.length; i++){
            if(leftMax[i]!=0 && rightMax[i]!=0){
                int min = Math.min(leftMax[i],rightMax[i]);
                sum = sum + (min-num[i]);
            }
        }


        return sum;
    }


    public static int divide(int dividend, int divisor) {

        int s1 = 1;
        int s2 = 1;

        if (dividend<0){
            dividend = -dividend;
            s1 = -1;
        }
        if (divisor<0){
            divisor = -divisor;
            s2 = -1;
        }

        int count = 0;


        while(dividend>divisor){
            dividend = dividend-divisor;
            ++count;
        }

       
         if (s1==1 && s2==1)return count;
        if (s1==-1 && s2==-1)return count;
        else if (s1==-1 || s2==-1)return -count;
        else  return count;

    }
    public static void main(String[] args) {
//     int x = 3749;
//        System.out.println(intToRoman(x));

        System.out.println(divide(7,-3));


    }
}
