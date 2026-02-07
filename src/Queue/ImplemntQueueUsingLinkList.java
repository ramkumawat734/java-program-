package Queue;



public class ImplemntQueueUsingLinkList {

    public  static class  Node {
       int data;
       Node next;

        Node(int data) {
            this.data= data;
        }
    }

    public  static class Queue{

        Node head;
        Node tail;
        int size = 0;
        public  void  add(int x){
          Node n= new Node(x);
          if (head==null){
              head = tail = n;
          }
          else {
              tail.next = n;
              tail = tail.next;
          }
          size++;
        }

        public  int remove(){
            int data = head.data;
            head = head.next;
            --size;
            return data;
        }

        public  int size(){
            return size;
        }

        public  void display(){
            Node temp = head;
            while (temp!= null){
                System.out.print(temp.data+" ");
                temp= temp.next;
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {

        Queue q = new  Queue();
        q.add(10); // 10
        q.add(20); // 10 20
        q.add(30); // 10 20 30
         q.display();
         q.add(40);
         q.display();
        System.out.println(q.size());
        q.remove();
        q.display();


    }
}
