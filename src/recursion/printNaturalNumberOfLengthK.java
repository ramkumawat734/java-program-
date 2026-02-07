package recursion;

public class printNaturalNumberOfLengthK {
    public  static  void  print(int k,int i){

        if (i==k) return;
        System.out.print(i+" ");
        print(k,i+1);
    }
    public static void main(String[] args) {
        int k = 20;
        print(k,1);
    }
}
