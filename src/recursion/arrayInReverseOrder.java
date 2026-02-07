package recursion;

public class arrayInReverseOrder {

     public  static  int  print(int num[],int i,int target){

          if (i==num.length)return -1;
         if (num[i]==target)return i;
         return  print(num,i+1,target);

     }
    public static void main(String[] args) {

        int num[] = {1,2,3,4,5,6};
        int taget = 2;
        System.out.println( print(num,0,taget));
    }
}
