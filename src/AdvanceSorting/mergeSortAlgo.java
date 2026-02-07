package AdvanceSorting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;

public class mergeSortAlgo {


    public  static  void  print(int[] arr){
        for (int ele: arr) System.out.print(ele+" ");
    }

    static  int count =0;
    public  static  void  merge(int a[], int b[],int[]c){
        int i  =0,j=0,k=0;
        //int c[] = new int[a.length+b.length];
        while (i<a.length && j<b.length){
            if(a[i]<=b[j])c[k++]= a[i++];
            else{
                c[k++]=b[j++];
                count = count+(a.length-1-i+1);
            }
        }
        while (i<a.length)c[k++]=a[i++];
        while (j<b.length)c[k++]= b[j++];
       // print(c);
    }

    public  static  void  mergeSort(int num[]){
        int n = num.length;
          if (num.length==1)return;
        int a[] = new int[n/2];
        int b[] = new int[n-n/2];

        for (int i =0; i<n/2; i++) a[i] = num[i];
        for (int j =0; j<n-n/2; j++)b[j]=num[j+n/2];

        mergeSort(a);
        mergeSort(b);

       merge(a,b,num);

    }


    public  static  int  binarySearch(ArrayList<Integer> list , int low , int high, HashSet<Integer> set,int idx){
        int x =-1;

        while (low<=high){

            int mid = low+(high-low)/2;

            if (list.get(mid)==list.get(idx))low = mid+1;

            else if (set.contains(list.get(mid))){
                x = list.get(mid);
                high = mid-1;
            }
            else {
                low = mid+1;
            }

        }
        return x;
    }


    public static void main(String[] args) {
       int num[] = {2, 6, 9, 1, 3, 2};
//
//        mergeSort(num);
//        System.out.println(count);



        ArrayList<Integer> list = new ArrayList<>();

        for (int ele:num)list.add(ele);

        Collections.sort(list);

        ArrayList<Integer> ansList = new ArrayList<>();

        int n = list.size()-1;

        HashSet<Integer> set = new HashSet<>();

        set.add(num[n]);
        ansList.add(-1);

        for (int i =n-1; i>=0; i--){
            int idx = list.indexOf(num[i]);

            int low = idx+1;
            int mid = low+(n-low)/2;
             int high = n;
            int x =-1;

           int a = binarySearch(list,low,mid,set,idx);
//           int b = binarySearch(list,mid+1,high,set,mid);

            ansList.add(Math.min(a,-1));

            set.add(num[i]);


        }


        int low =0;
        int high = n;

        while (low<high){
            int temp = ansList.get(low);
            ansList.set(low,ansList.get(high));
            ansList.set(high,temp);
            low++;
            high--;
        }
        System.out.println(ansList);


    }
}
