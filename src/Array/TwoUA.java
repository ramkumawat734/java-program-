package Array;

import java.util.ArrayList;

public class TwoUA {


    public static ArrayList<Integer> findUnion(int a[], int b[]) {
       ArrayList<Integer> ans  = new ArrayList<>();
           int n = a.length-1;
           int m = b.length-1;
          int i =0;
          int j =0;

          // take both array with distict element
           int p=0;
           for ( p =0; p<n; p++)if (a[p]!=a[p+1])a[i++] = a[p];
           a[i]=a[p];

//        for (int x = 0; x<=i; x++) System.out.print(a[x]+" ");
//        System.out.println();

           int q;
           for (q= 0; q<m; q++)if (b[q]!=b[q+1])b[j++]= b[q];
           b[j]= b[q];

      //  for (int x = 0; x<=j; x++) System.out.print(b[x]+" ");

            p=0;
            q=0;

            while (p<=i && q<=j){
                if (a[p]==b[q]){
                    ans.add(a[p]);
                    p++;
                    q++;
                }
                else if (a[p]<b[q]){
                    ans.add(a[p]);
                     p++;
                }
                else {
                    ans.add(b[q]);
                    q++;
                }
            }
        for (int k =p; k<=i; k++)ans.add(a[k]);
        for (int l=q; l<=j; l++)ans.add(b[l]);

     //   for (int ele: ans) System.out.print(ele+" ");

     return ans;
    }
    public static void main(String[] args) {
        int a[] = {1, 2, 3,3,3, 4, 5};
        int b[] = {1, 2, 3, 6,6,6,6,7,7,7,7};

       ArrayList<Integer> al =  findUnion(a,b);

      // for (int ele: al) System.out.print(ele+" ");
    }
}
