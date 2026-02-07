package String;

public class StringToInt {

    public static int myAtoi(String s) {

        s = s.trim();

        int i =0;
        int sign = 1;

        if (s.charAt(i)=='-'){
            sign =-1;
            i++;
        }

         long num =0;

        while (i<s.length() && Character.isDigit(s.charAt(i))){
          num = num*10+(s.charAt(i)-'0');

          if (sign==-1 && num<Integer.MIN_VALUE)return Integer.MIN_VALUE;
          if (sign==1 && num>Integer.MAX_VALUE)return Integer.MAX_VALUE;

          i++;
        }

     return (int)(sign*num);
    }
    public static void main(String[] args) {

      String  s = "1337c0d3";
        System.out.println(myAtoi(s));
    }
}
