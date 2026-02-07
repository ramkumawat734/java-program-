package Array;

public class tripletSum {
    public static void main(String[] args) {


        int arr[] = {65 ,-22 ,-35 ,17, 30 ,99 ,-86, 69 ,7, 90, -2 ,-51, 69, 51 ,47};

        int ans = 0;
       boolean flag = false;
        for (int i=0; i<arr.length-1; i++){
            for (int j = i+2; j<arr.length; j++){
                if (arr[i]+arr[i+1]+arr[j]==0){
                    System.out.println(true);
                }
            }
        }



    }
}
