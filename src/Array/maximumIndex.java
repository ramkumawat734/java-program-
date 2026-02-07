package Array;

public class maximumIndex {

    public static  int maxIndexDiff(int[] arr) {



        int n = arr.length;

        if (n==1)return 0;
        if (n==2){
            if (arr[0]<=arr[1])return 1;
        }
        int[] leftMin = new int[n];
        int[] RightMax = new int[n];

        leftMin[0] = arr[0];
        int k =0;

        for(int i =1; i<n; i++){
         if (arr[i]<leftMin[k]){
             leftMin[++k] = arr[i];
         }
         else leftMin[++k] = leftMin[k-1];
        }
        for (int ele: leftMin) System.out.print(ele+" ");
        System.out.println();
          k =n;

         RightMax[--k]= arr[n-1];

        for(int i =n-2; i>=0; i--){
            if (arr[i]>RightMax[k]){
                RightMax[--k] =arr[i];
            }
            else  RightMax[--k] =RightMax[k+1];
        }

        for (int ele: RightMax) System.out.print(ele+" ");

        int i =0;
        int j =0;

        int mx = 0;
     boolean flag = true;

        while (i<n && j<n){
            if (leftMin[i]<=RightMax[j]){
                int diff = j-i;
                mx = Math.max(diff,mx);
                j++;
            }
            else {
                int diff = j-(i+1);
                mx = Math.max(diff,mx);
                i++;
            }
        }




    return mx;
    }

    public static void main(String[] args) {

        int arr[] = {28 ,19 ,21 ,14 ,24 ,22, 16, 15, 22, 16, 22, 19, 27, 8 ,27};
        System.out.println(maxIndexDiff(arr));
    }
}
