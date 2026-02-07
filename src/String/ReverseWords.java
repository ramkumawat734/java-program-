package String;

import java.util.Arrays;

public class ReverseWords {

//     public static  String rev(String s, int low , int high){
//         String ans = "";
//         for (int i =high; i>=low; i--){
//              ans = ans+s.charAt(i);
//         }
//         return ans;
//     }
//   public static  String reverseWords(String str) {
//       StringBuilder sb = new StringBuilder(str);
//       String s = new String(sb.reverse());
//
//       int low = 0;
//       int high =0;
//       String ans ="";
//       while (high<s.length()){
//
//           if (  s.charAt(high)=='.'){
//               ans = ans + rev(s,low,high-1)+'.';
//               high++;
//               low = high;
//           }
//           else high++;
//       }
//      if(high==s.length())ans+=rev(s,low,high);
//       return ans;
//    }
    public static void main(String[] args) {

//     String s = "i.like.this";
//        System.out.println(reverseWords(s));

        char[] a ={'a','b','c'};
        char[] b = {'a','b','c'};

        Arrays.sort(a);
        Arrays.sort(b);

         if (Arrays.equals(a,b)) System.out.println(true);
         else System.out.println(false);

         String o = "ram";
         String j = "ram";
         if (o.equals(j)) System.out.println(true);


    }
}
