package recursion;

public class printArrayUsingRecursion {

    public static void print(String s, int n){

        if(n==s.length())return;
       if (s.charAt(n)!='a') System.out.print(s.charAt(n));
       print(s,n+1);
    }
    public static void main(String[] args) {
       String s = "Ram kumawat";
       int i =0;
       print(s,i);
    }
}
