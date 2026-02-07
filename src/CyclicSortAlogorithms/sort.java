package CyclicSortAlogorithms;

public class sort {

    public  static  void  Csort(int[] arr){
        int n = arr.length;
         int i =0;


         while (i<n){
             int idx  = arr[i]-1;
             if ((arr[i]-1)==i){
                 i++;
             }
             else {

                 if(arr[idx]==arr[i])i++;
                 else {
                int temp =  arr[i];
                arr[i] = arr[idx];
                arr[idx] = temp;
             }
         }}

    }

    public static void main(String[] args) {
//        int num[] = {1,3,4,3,5,6};
//         Csort(num);
//         for (int ele: num) System.out.print(ele+" ");

         String s =new String("ram");
         String s1 =new String("ram");

         if (s==s1) System.out.print("yes");
         else System.out.print("no");

//        boolean[]arr = new boolean[3];
//        for (boolean ele: arr) System.out.print(ele+" ");



//
//        for (int ele: num) System.out.print(ele+" ");
//        System.out.println();
//
//        Csort(num);
//
//        for (int ele: num) System.out.print(ele+" ");
    }
}
