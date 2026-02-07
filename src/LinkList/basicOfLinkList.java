package LinkList;

public class basicOfLinkList {

    public static void main(String[] args) {
          Node obj = new Node(12);
          Node obj1 = new Node(23);
          Node obj2 = new Node(34);
         Node obj3 = new Node(56);
         Node obj4 = new Node(99);
         Node obj5 = new Node(98);

         obj.Next = obj1;
         obj1.Next = obj2;
         obj2.Next = obj3;
         obj3.Next = obj4;
         obj4.Next = obj5;
          Node temp = obj;
         while (temp!=null){
             System.out.println(temp.value);
             temp = temp.Next;
         }


    }
}
