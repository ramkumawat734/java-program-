package String;

public class multiplyTwoString {
    public  static  String multiplyStrings(String s1,String s2) {

        int n1 = s1.length();
        int n2 = s2.length();

        StringBuilder sb = new StringBuilder();
        boolean flag = false;
         int sum1 = 0;
         int sum2 = 0;

         if (s1.charAt(0)=='-'|| s2.charAt(0)=='-')flag = true;

         int k =0;
         int l = 0;
         while (k<n1){
             if (s1.charAt(k)!='0'&& s1.charAt(k)!='-' )break;
             else k++;
         }

         while (l<n2){
             if (s2.charAt(l)!='0' && s2.charAt(l)!='-' )break;
             else  l++;
         }



        for (int i =k; i<n1; i++){
            int x = (int) (s1.charAt(i));
            int a = x- 48;
            sum1 = sum1 * 10 + a;

        }

        for (int j = l; j<n2; j++){
            int x = (int) (s2.charAt(j));
            int a =x-48;
            sum2 = sum2 * 10 + a;
        }



         int finalsum = sum1*sum2;
          if (finalsum==0)return "0";
        while (finalsum>0){//2020545
            sb.append(finalsum%10);
            finalsum = finalsum/10;
        }

        if (flag)sb.append('-');
     return  sb.reverse().toString();
    }
    public static void main(String[] args) {
        String s1 = "-33";
        String s2 = "00000";
//        System.out.print((int)'-');
        System.out.println(multiplyStrings(s1,s2));

    }
}
