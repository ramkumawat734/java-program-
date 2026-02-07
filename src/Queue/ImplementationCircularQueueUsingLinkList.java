package Queue;

public class ImplementationCircularQueueUsingLinkList {
    public  static  class  Node{
        int data;
        Node next;
        public Node(int data){
          this.data = data;
        }

    }

    public  static  class  cql{

        Node head;
        Node tail;
        int size= 0;

        public  void add(int x){

            if (size==0){
                Node NN = new Node(x);
                head =NN;
                tail = NN;
                size++;
            }
            else {
                Node NN = new Node(x);
                tail.next = NN;
                tail = NN;
                tail.next = head;
                size++;

            }
        }

        public  int remove(){
            int val = head.data;
            if (size==0)return -1;
            else{
                  head = head.next;
                  tail.next = head;
                  size--;
            }
            return val;
        }

        public  void  dispaly(){
            Node temp = head;

            for (int i =1; i<=size; i++){
                System.out.print(temp.data+" ");
                temp = temp.next;
            }
            System.out.println();

        }

    }


    public static void main(String[] args) {

        cql cq   = new cql();
        cq.add(10);
        cq.add(2);
        cq.add(30);
        cq.add(50);
        cq.dispaly();
        cq.remove();
        cq.dispaly();
        cq.add(200);
        cq.dispaly();
        cq.remove();
        cq.remove();
        cq.remove();
        cq.dispaly();

    }
}
