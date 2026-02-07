package LinkList;

    class  sdt{
        Node head;
        Node tail;
         int size ;

        void  insertAtLast(int value){
            Node temp = new Node(value);
            if (head==null){
                head = temp;
                tail = temp;
            }
            else {
                tail.Next = temp;
                tail = temp;
            }
            size++;
        }

        void display(){
            Node temp = head;
            while (temp!=null){
                System.out.print(temp.value+" ");
                temp = temp.Next;
            }
            System.out.println();

        }

        void  insertAtStart(int value){
             Node temp = new Node(value);
             temp.Next=head;
             head=temp;
             size++;
        }

        void  insertAtIn(int index , int value){
            Node temp = new Node(value);
            Node x = head;

            for (int i =1; i<=index-1; i++){
                x =x.Next;
            }
            temp.Next= x.Next;
            x.Next = temp;
        }

         int getElement(int index){
            Node x = head;
            for(int i =1; i<=index; i++){
                x = x.Next;
            }
            return x.value;
         }

         void deleteAtHead(){
            head = head.Next;
            size--;
         }
         void deleteAtIndex(int index){
          Node temp = head;
          for (int i =1; i<index-1; i++){
              temp = temp.Next;
          }
          temp.Next = temp.Next.Next;
        }


        int  getKthFromLast(Node head, int k) {
            int size =0;
            Node temp = head;
            while(temp!=null){
                size++;
                temp = temp.Next;
            }
            if(k>size) {
                return -1;
            }
             int n = size-k-1;
              Node t = head;
            int i =0;
            while (t!=null){
                if (i==n)return t.Next.value;
                else  t= t.Next;
                i++;
            }
//
            return size;
        }

    }

public class ll {
    public static void main(String[] args) {
         sdt num = new sdt();
         num.insertAtLast(10);
         num.insertAtLast(20);
         num.insertAtLast(30);
         num.insertAtLast(40);
         num.insertAtLast(50);

        System.out.println( num.getKthFromLast(num.head,5));

//         num.display();
//         num.deleteAtHead();
//         num.display();
//        System.out.println(num.size);

      //  System.out.println(num.getElement(3));

//
//          num.display();
//        System.out.println(num.size);
//         num.insertAtStart(100);
//     //   System.out.println(num.size);
//          num.display();
//        System.out.println(num.size);
//
//         num.display();
//        num.insertAtIn(3,50);
//        num.display();
    }
}
