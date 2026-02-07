package Binary_Search;

public class maximum_One_In_Two_Array {



    public  static  int BinarySearch(int i, int num[][]){
        int low =0;
        int n = num[0].length;
        int high = num[0].length-1;
        int lb = num[0].length;

        while (low<=high){
            int mid = low+(high-low)/2;
            if (num[i][mid]>=1){
                lb= mid;
                high = mid-1;
            }
            else low = mid+1;
        }
        //System.out.println(num[0].length);
      //  System.out.println("lb:"+lb);
         int count = n-lb;
        System.out.println("count:"+count);
         return count;
    }

    public static void main(String[] args) {

        int num[][] ={{1,1,1,1}
                     ,{0,0,1,1},
                      {0,0,0,1},
                      {0,1,1,1}};





//        int min = Integer.MIN_VALUE;
//        int n  = num.length;
//        int i =0;
//        int row =-1;
//
//
//        while (i<n){
//            int a = BinarySearch(i,num);
//            if (a>min){
//                min=a;
//                row = i;
//
//            }
//            i++;
//
//        }
//        System.out.println(row);
    }
}
