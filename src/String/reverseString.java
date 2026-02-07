package String;

public class reverseString {

//    public  static  String  reverse(StringBuilder sb ){
//
//    }
    public static String reverseWords(String s) {
        int i =0;
        int j = s.length()-1;
        while (i<j){
            if (s.charAt(i)==' ' && s.charAt(j)!=' '){
                i++;
            }
            else if (s.charAt(i)!=' ' && s.charAt(j)==' ')j--;

            else if(s.charAt(i)==' ' && s.charAt(j)==' '){
                i++;
                j--;
            }
            else break;
        }
        StringBuilder ans = new StringBuilder();

       while (j>=i){
           char ch = s.charAt(j);
           if (ch!=' '){
               j--;
           }
//           else {
//               ans.append(reverse(sb));
//           }
//
//       }
//
//
//        return ans;
    }
     return "frg";
    }
    public static void main(String[] args) {
//         String s = "  i like this program very much ";
//        System.out.println(reverseWords(s));

        int ran = (int) Math.floor((1000+9999-1000)*Math.random());
        System.out.println(ran);
    }
}
