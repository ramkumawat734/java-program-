package String;

public class circleString {


    public static int isCircle(String num[]) {
         int n = num.length;
        for (int i =0; i<=n-2; i++){

            String str1 = num[i];
            String str2 = num[i+1];
            char a = str1.charAt(str1.length()-1);
            char b = str2.charAt(0);
            if (a!=b) return 0;
        }

        char a = num[0].charAt(0);
        char b = num[n-1].charAt(num[n-1].length()-1);
        if (a==b)return 1;
         else return 0;
    }

    public static void main(String[] args) {

        String num[] = {"ceee","eeece" ,"ddbc"};
        System.out.println(isCircle(num));

    }
}
