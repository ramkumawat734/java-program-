package CyclicSortAlogorithms;

import LinkList.Node;

import java.util.LinkedList;

public class missing {
   public static int missingNumber(int arr[]) {

       // second approach

       int n = arr.length+1; // n = 5
       int i =0;

       while (i<arr.length){ // o<4  || 1<4
           int idx = arr[i]-1; // idx = 1 || idx = 2
           if (arr[i]==n) i++; //  1==5 || 2==5 ||
           if ((arr[i]-1)== i) i++; // 1-1 =0 ==0 , i = 1;

           else {
               int temp = arr[i];
               arr[i] = arr[idx];
               arr[idx] = temp;
           }
       }

       for (int j =0; j<arr.length; j++){
           if ((arr[j]-1)!=j)return (j+1);
       }

       return 77;

//       boolean[] flag = new boolean[arr.length+1];
//
//       for (int i =0; i<arr.length; i++){
//          flag[arr[i]-1] = true;
//       }
//
//       for (int j=0; j<flag.length; j++){
//           if (!flag[j])return j+1;
//       }
//       return  -1;
    }


    public  static  int x(int n){
       if (n==3){
           return 1;
       }
       else {
           return  x(n-1)+x(n-1)+1;
       }
    }



    public static void main(String[] args) {

       

//        int n = 6;
//        System.out.println(x(n));
//       int num[] = {1,4,3,5};
//        System.out.println(missingNumber(num));

    }
}
