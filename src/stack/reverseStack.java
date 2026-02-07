package stack;

import java.util.Stack;

public class reverseStack {

    public static void  reverse(Stack<Integer> st){

        if (st.size()==0)return;

    }

    public static void main(String[] args) {

        Stack<Integer> st = new Stack<>();

         st.push(1);
         st.push(2);
         st.push(3);
         st.push(4);
         st.push(5);
         st.push(6);

        System.out.println(st);
         reverse(st);
        System.out.println(st);
    }
}
