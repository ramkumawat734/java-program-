package stack;

import java.util.Stack;

public class printStackRec {
    public static   void  displayRec(Stack<Integer> st){
     if (st.size()==0) {
         st.push(6);
          return;
     }
     int x = st.pop();
     displayRec(st);
     st.push(x);

    }
    public static void main(String[] args) {

        Stack<Integer> st = new Stack<>();
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
        st.push(5);
        displayRec(st);
         st.pop();
        System.out.print(st);



    }
}
