package Queue;

import kotlin.jvm.Throws;

public class CircularQueue {

    public  static  class  cqa {

        int front = -1;
        int rear = -1;
        int size =0;

        int[]arr = new int[5];

        public void add(int x) throws Exception {

            if (size==0){
                front = rear = 0;
                arr[0] = x;
                size++;
            }
           else if (size==arr.length)throw  new Exception("cant add");
            else if (rear<arr.length-1){
                arr[++rear] =x;
                size++;
            }
            else if (rear==arr.length-1){
                rear=0;
                arr[0] = x;
                size++;
            }
        }

        public  int remove() throws Exception {

            if (arr.length==0) throw new Exception("Can't Remove from  Queue");

            else if (front < rear) {
                int val = arr[front];
                front++;
                size--;
                return val;
            }
            else{
                int val = arr[front];
                front=0;
                return val;
            }
        }

        public int peek(){
            return arr[rear];
        }

        public  void  display(){
            if (front<=rear){
                for (int i =front; i<=rear; i++){
                    System.out.print(arr[i] +" ");
                }
                System.out.println();
            }
            else {
                for (int i = front; i<arr.length; i++){
                    System.out.print(arr[i]+" ");
                }
                for (int  j = 0; j<=rear; j++){
                    System.out.print(arr[j]+" ");
                }
                System.out.println();
            }
        }
    }

    public static void main(String[] args) throws Exception {

        cqa cq  = new cqa();
        cq.add(10);
        cq.display(); // 10
        cq.add(20);
        cq.display();
        cq.add(30);
        cq.display();
        cq.add(40);
        cq.display();
        cq.add(50);
        cq.display();
        cq.remove();
        cq.remove();
        cq.display();
        cq.add(60);
        cq.display();
        cq.add(70);
        cq.display();
        cq.add(70);
        cq.display();

    }
}
