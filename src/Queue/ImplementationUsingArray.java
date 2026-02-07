package Queue;

import java.util.Arrays;
import java.util.Queue;

public class ImplementationUsingArray {

    public static class Queue {

        int arr[] = new int[100];
        int f = -1;
        int r = -1;
        int size = 0;

        public void add(int x) {
            if (r == arr.length - 1) {
                System.out.print("queue is full !!!");
                return;
            }
            if (f == -1) {
                f = r = 0;
                arr[0] = x;
            } else {
                arr[++r] = x;
            }
            size++;
        }

         public  int remove(){
             size--;
            return  arr[f++];

         }
         public  int peek(){
            return arr[f];
         }

         public  void display(){
            for (int i = f; i<=r; i++){
                System.out.print(arr[i]+" ");
            }
             System.out.println();
         }
    }


    public static void main(String[] args) {

        Queue q = new Queue();
        q.add(10);
//        q.display();
        q.add(20);
        q.add(30);
        q.add(40);
        q.display();
        System.out.println(q.size);
        q.remove();
        q.display();
        System.out.println(q.size);
        System.out.println(q.peek());

    }
}
