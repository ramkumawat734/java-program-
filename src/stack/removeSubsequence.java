package stack;

import java.util.Stack;

public class removeSubsequence {
    public  static  int[] remove(int[] num){

        Stack<Integer> st = new Stack<>();
        int n = num.length;
        int i =0;
        while (i<n) {
            if (st.size() == 0 || st.peek() != num[i]) st.push(num[i++]);
            if (st.peek() == num[i]) {
                if (i != (n - 1) && st.peek() == num[i + 1]) {
                    i++;
                } else {
                    st.pop();
                    i++;
                }
            }
        }

        int ans[] = new int[st.size()];
            for (int j =ans.length-1; j>=0; j--){
                ans[j] = st.pop();
            }

            return ans;
    }
    public static void main(String[] args) {
        int num[] = {2,2,3,7,7,5,5,8,7,9,9,9};
        int ans[] = remove(num);
        for (int ele:ans) System.out.print(ele+" ");
    }
}
