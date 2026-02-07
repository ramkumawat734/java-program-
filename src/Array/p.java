package Array;

import java.util.*;

class p {


     public  static int maxLen(String s) {

        Stack<Character> st = new Stack<>();


        int mx = 0;
        int i =0;
         int count =0;

        while (i<s.length()){
            if(s.charAt(i)=='('){
                st.push(s.charAt(i));
                i++;
            }
            else {

                while (!st.isEmpty() && i<s.length()){

                    if (s.charAt(i)==')'){
                        count =count+2;
                        st.pop();
                        i++;
                    }
                    else {
                        i++;
                        break;
                    }
                }

                if (st.isEmpty()){
                    System.out.println(count);
                    mx = Math.max(count+mx,mx);
                    count=0;
                }
                else  {
                    System.out.println(count);
                    mx = Math.max(count,mx);
                }


            }

        }

        return mx;

    }


    public  static  void  reverse(ArrayList list){

         int low =0;
         int high = list.size()-1;

         while (low<high){
             int temp = (int) list.get(low);
             list.set(low,list.get(high));
             list.set(high,temp);
             low++;
             high--;
         }
    }

    public  static ArrayList<Integer> addToArrayForm(int[] num, int k) {
     int n  = num.length-1;
        ArrayList<Integer>  list = new ArrayList<>();
     int c = k;
     for (int i = n; i>=0; i--){
         int x = num[i]+c;
         int rem = x%10;
         c = x/10;
         list.add(rem);
     }

     if(c!=0)list.add(c);
     reverse(list);

        return list;
    }


    public static String addBinary(String s1, String s2) {

       int i =s1.length()-1;
       int j = s2.length()-1;
       char c = '0';

       StringBuilder sb = new StringBuilder();

       while (i>=0 && j>=0){

           char ch1 = s1.charAt(i);
           char ch2 = s2.charAt(j);

            if (ch1=='1' && ch2=='1' && c=='1'){
                sb.append(1);
                c='1';
            }
            else if (ch1=='1' && ch2=='1' && c=='0'){
                sb.append(0);
                c ='1';
            }
           else  if (ch1=='1' && ch2=='0' && c=='1'){
               sb.append(0);
               c='1';
            }
            else  if (ch1=='1' && ch2=='0' && c=='0'){
                sb.append(1);
                c='0';
            }
            else  if (ch1=='0' && ch2=='1' && c=='0'){
                sb.append(1);
                c='0';
            }
            else  if (ch1=='0' && ch2=='1' && c=='1'){
                sb.append(0);
                c='1';
            }
            else  if (ch1=='0' && ch2=='0' && c=='1'){
                sb.append(1);
                c='0';
            }
            else {
                sb.append(0);
                c='0';
            }
            i--;
            j--;

       }

        System.out.println("c:"+c);
        System.out.println("j:"+j);
        while (i>=0){

            char ch1 = s1.charAt(i);

            if (ch1=='1'&& c=='1'){
                sb.append(0);
                c='1';
            }
            else  if (ch1=='1'&& c=='0'){
                sb.append(1);
                c='0';
            }
            else  if (ch1=='0'&& c=='1'){
                sb.append(1);
                c='0';
            }
            else {
                sb.append(0);
                c='0';
            }
            i--;
        }

        while (j>=0){

            char ch1 = s2.charAt(j);

            if (ch1=='1'&& c=='1'){
                sb.append(0);
                c='1';
            }
            else  if (ch1=='1'&& c=='0'){
                sb.append(1);
                c='0';
            }
            else  if (ch1=='0'&& c=='1'){
                sb.append(1);
                c='0';
            }
            else {
                sb.append(0);
                c='0';
            }
            j--;

        }


        if (c=='1'){
           sb.append(1);
        }
        String ans = sb.toString();
        ans = ans.replaceFirst("^0+", "");

        return ans;
    }


    public static int[] productExceptSelf(int arr[]) {

         int mn = Integer.MAX_VALUE;
         int mx = Integer.MIN_VALUE;

        boolean flag = false;

        int ans[] = new int[arr.length];
        int k =0;


        int right= 1;

        for(int i =0; i<arr.length; i++){
            if(arr[i]!=0) right= right*arr[i];
            else {
                mn = Math.min(mn,i);
                mx = Math.max(mx,i);
                flag= true;
            }
        }

        System.out.println(mn);
        System.out.println(mx);

        if(flag){
            for(int i =0; i<arr.length; i++){
                if(arr[i]!=0)ans[k++] = 0;
                else break;
            }

            if (mn==k && mx==k){
                ans[k++]=right;
            }
            else  ans[k++]=0;
            for(int i =k; i<arr.length; i++){
                ans[k++] =0;
            }
        }
        else{

            for(int i = 0; i<arr.length; i++){
                ans[k++] = right/arr[i];
            }

        }


        return ans;

    }

    public static boolean increasingTriplet(int[] nums) {
         int n = nums.length;
        boolean left[] = new boolean[n];
        boolean right[] = new boolean[n];


        int mn = nums[0];
        int mx = nums[n-1];

        for (int i =1; i<n; i++){
            if (mn>=nums[i]){
                left[i] = false;
                mn = nums[i];
            }
            else {
                left[i] =true;
            }
        }

        for (int i =n-2; i>=0; i--){
          if (nums[i]<mx){
             right[i] = true;
          }
          else {
              right[i] =false;
              mx = nums[i];
          }
        }

        for (boolean ele: left) System.out.print(ele+"  ");
        System.out.println();
        for (boolean ele: right) System.out.print(ele+"  ");

        for (int i =0; i<n; i++){
          if (left[i]== true && right[i]==true)return true;
        }



        System.out.println();


     return false;
    }

    public  static int lengthOfLIS(int[] nums) {
         int n = nums.length;
         int mx = Integer.MIN_VALUE;

       for (int i =0; i<n; i++){
           int count =1;
           int x = nums[i];
           for (int j = i+1; j<n; j++){
             if(x<nums[j]){
                 ++count;
                 x = nums[j];
             }
           }
           mx = Math.max(mx,count);
       }
       return mx;
    }


     public  static  int single(int[] arr) {

         int n =arr.length-1;
         if (n==1)return arr[0];

         int low = 0;
         int high = n;

         int ans =0;
         while (low<=high){
             int mid = low+(high-low)/2;
             if (low==high){
                 ans = mid;
                 return ans;
             }
             else if (mid==0|| mid==n){
                 break;
             }
             else if (arr[mid]!=arr[mid-1] && arr[mid]!=arr[mid+1])return arr[mid];
             else if ((mid%2==0) && arr[mid]!=arr[mid-1])low = mid+1;
             else if ((mid%2==0) && arr[mid]==arr[mid-1]) high = mid-1;
             else if ((mid%2!=0) && arr[mid]!=arr[mid-1]) high=mid-1;
             else  low = mid+1;
         }

         for (int i = low; i<high; i++){
             if (arr[i]!=arr[i+1])return arr[i];
         }
         return -1;
    }


    public  static int maxCircularSum(int arr[]) {

        int mx   = Integer.MIN_VALUE;

        int curr = 0;
        int total =0;

        int minSub = Integer.MAX_VALUE;

        for(int i =0; i<arr.length; i++){

            total = total+arr[i];

            curr = curr+arr[i];

            minSub = Math.min(curr,minSub);

            mx = Math.max(curr,mx);

            if(curr<0)curr =0;

        }

        if (mx<0)return mx;

        System.out.println(minSub);
        return -1;

    }


    static boolean isPerfect(int n) {

        int s =0;

        for(int i =1; i<=22; i++){
            if(496 %i==0) System.out.println(i);
        }


        if(s==n)return true;
        return false;

    }


    public  static ArrayList<Integer> maxOfSubarrays(int[] arr, int k) {
         ArrayList<Integer> ansList = new ArrayList<>();

        ArrayList<Integer> kList = new ArrayList<>();

        for (int i=0; i<k; i++)kList.add(arr[i]);
        Collections.sort(kList);
        int n = kList.size()-1;

        ansList.add(kList.get(n));



       int low =1;
       int high = k;

       while (high<arr.length){

         kList.remove((Integer) arr[low - 1]);


           int TargetIndex = Collections.binarySearch(kList,arr[high]);

         if (TargetIndex<0) TargetIndex = -TargetIndex-1;

//           System.out.println(kList.size());
//           System.out.println(TargetIndex);

          kList.add(TargetIndex,arr[high]);

           ansList.add(kList.get(kList.size()-1));
//           System.out.println(ansList);
         low++;
         high++;
       }

        System.out.println(ansList);
      return ansList;
    }

    static void perfect(int n){
         for (int i = 6; i<n; i++){
             if (isPerfect(i)){}
         }
    }
    public static void main(String[] args) {

       int arr[] = {1, 2, 3, 1, 4, 5, 2, 3, 6};
       int  k = 3;

       maxOfSubarrays(arr,k);

    }
}