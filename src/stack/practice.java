package stack;



public class practice {

    public  static  class Stack{
        Node head = null;
        void  push(int x){
            Node temp = new Node(x);
            temp.Next = head;
            head = temp;
        }

        void Display(){
            Node temp = head;

            while (temp!=null){
                System.out.print(temp.data+" ");
                temp = temp.Next;
            }
            System.out.println();
        }

    }


    public static void main(String[] args) {

        Stack st  = new Stack();
        st.push(10) ;// 10
        st.Display();
        st.push(20);
        st.Display();

    }
}
