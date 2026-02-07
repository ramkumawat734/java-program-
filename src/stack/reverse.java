package stack;

import java.util.Scanner;
import java.util.Stack;

public class reverse {
    public static void main(String[] args) {

        Stack<Integer> st = new Stack<>();
        Scanner sc = new Scanner(System.in);

//int n ;
//        System.out.println("enter thr number of ele:");
//        int   n = sc.nextInt();
//        System.out.println("enter the ele:");
//        for (int i =0; i<n; i++){
//            int ele = sc.nextInt();
//            st.push(ele);
//        }
//
//        System.out.println(st);

        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
        st.push(5);
//
//        System.out.println(st);
//        Stack<Integer> rt = new Stack<>();

//        while (st.size()>0){
////            int x = st.peek();
//            rt.push(st.pop());
//        //    st.pop();
//        }
//        System.out.println(rt);
//        Stack<Integer> gt = new Stack<>();
//        while(rt.size()>0){
//            st.push(rt.pop());
//        }
//        System.out.println(st);
//    }


        int n = st.size();
        int num[] = new int[n];

        for (int i =n-1; i>=0; i--){
            num[i] = st.pop();
        }
        for (int i =0; i<n; i++){
            System.out.print(num[i]+" ");
            st.push(num[i]);
        }
    }

}
