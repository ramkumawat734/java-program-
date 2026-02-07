package String;

public class reverseWholeString {

    public  static String singleString(int idx,String sb){

        StringBuilder ans = new StringBuilder();
        //  String ans = "";
        for (int i=idx; i>=0; i--){
            char ch =sb.charAt(i);
            if (ch==' '){
               // if (i==0)return ans.reverse().toString();
                ans.append(" ");
                return ans.reverse().toString();
            }
            else ans.append(ch);
        }
      //  System.out.println(ans.reverse());
        return "";
    }

    public  static  String  reverse(String s){
        int i =s.length()-1;

         StringBuilder sb  = new StringBuilder();

         while (i>=0){
             char ch = s.charAt(i);

             if (ch=='-'){
                 i--;
             }
             else {
                 String a =singleString(i,s);
                 sb.append(a);
                 i = i-a.length();
             }
         }
        int j;
        int k ;
         for ( j =0; j<sb.length(); j++){
             if (sb.charAt(j)!=' '){
                 break;
             }
         }
        for (k =sb.length()-1; k>=0; k--){
            if (sb.charAt(k)!=' '){
                break;
            }
        }

        StringBuilder finalAns = new StringBuilder();
        for (int m =j; m<=k; m++){
            finalAns.append(sb.charAt(m));
        }
      return finalAns.toString();
    }
    public static void main(String[] args) {

        String s = "   my name is ram "; // ans = ram is name my
        System.out.println(reverse(s));
    }
}
