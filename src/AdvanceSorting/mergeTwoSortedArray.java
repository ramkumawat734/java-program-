package AdvanceSorting;

public class mergeTwoSortedArray {

    public  static  void  print(int[] arr){
        for (int ele: arr) System.out.print(ele+" ");
    }
   public  static  void  merge(int a[], int b[]){
        int i  =0,j=0,k=0;
        int c[] = new int[a.length+b.length];

        while (i<a.length && j<b.length){
            if(a[i]<=b[j])c[k++]= a[i++];
            else c[k++]=b[j++];
        }
        while (i<a.length)c[k++]=a[i++];
        while (j<b.length)c[k++]= b[j++];
        print(c);
   }
    public static void main(String[] args) {

        int a[] = {10,40,60,70};
        int b[] = {20,30,50,80};

      merge(a,b);



    }
}
