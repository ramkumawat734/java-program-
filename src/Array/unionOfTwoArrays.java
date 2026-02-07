package Array;

import java.util.HashSet;

public class unionOfTwoArrays {
    public static int findUnion(int a[], int b[]) {

        HashSet<Integer> set =new HashSet<>();
        int n = a.length-1;
        int m = b.length-1;
        int i =n;
        int j =m;


        while(i>=0 && j>=0){

            if(a[i]==b[j]){
                set.add(a[i]);
                i--;
                j--;
            }

            else if(a[i]>b[j]){
                set.add(a[i]);
                i--;
            }
            else{
                set.add(b[j]);
                j--;
            }


        }

        for(int p = i; p>=0; p--)set.add(a[p]);

        for(int q = j; q>=0; q--)set.add(b[q]);

        return set.size();

    }
    public static void main(String[] args) {

        int a[] = {1,2,3,4,5};
        int b[] = {2,3,4};

        System.out.println(findUnion(a,b));
    }
}
