package recursion;

public class consicutiveOne {
    public  static  void  con(String s,int n){

        int m = s.length();
        if (m==n){
            System.out.println(s);
            return;
        }
        if (m==0 || s.charAt(m-1)=='0'){
            con(s+1,n);
            con(s+0,n);
        }
        else  con(s+0,n);
    }
    public static void main(String[] args) {

//        int n = 3;
//        con("",n);

        boolean a[] = new boolean[4];
        for (int i =0; i<a.length; i++){
            System.out.print(a[i]+" ");
        }


    }
}
