package recursion;

public class subset {

    public  static  void  print(String s ,String empt,int i){
        if (i==s.length()) {
            System.out.print(empt+" ");
            return;
        }
        print(s,empt+s.charAt(i), i+1);
        print(s,empt,i+1);

    }
    public static void main(String[] args) {
        String s = "ABC";
        String empt = "";
        int i =0;
        print(s,empt,i);
    }
}
