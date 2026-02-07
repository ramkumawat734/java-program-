package LinkList;

public class Deletenodeshavinggreatervalueonright {
    public static class meriKhudKiLinkLIst{

        Node head;
        Node tail;

        void  add(int value){
            Node temp = new Node(value);
            if (head==null){
                head = temp;
                tail = temp;
            }
            else {
                tail.Next = temp;
                tail = temp;
            }
        }
    }

    public  static Node  reverse(Node t){
        Node p = null;
        Node c = t;
        while(c.Next!=null){
            Node n = c.Next;
            c.Next = p;
            p = c;
            c = n;
        }
        c.Next = p;

        return  c;
    }


//   public static Node compute(Node head) {
//
//
//
//        Node temp = reverse(head);
//        Node c = temp;
//
//
//        int mx =  c.value;;
//         temp = c;
//        Node p = c;
//
//        while(temp!=null){
//            if(temp.value>mx){
//                mx = temp.value;
//                p.Next = temp;
//                p = temp;
//                temp = temp.Next;
//
//            }
//            else temp = temp.Next;
//        }
//       p.Next = null;
//
//
//     Node ans = reverse(c);
//
//
//
//        return ans;
//
//
//    }
//
//    public static void change(int arr[], int i, int j){
//
//        while(i<j){
//            int temp = arr[i];
//            arr[i] = arr[j];
//            arr[j] = temp;
//            i++;
//            j--;
//        }
//
//    }

    public static void change(int arr[], int i, int j){

        while(i<j){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }

    }

    public static Node reverseKGroup(Node head, int m) {

        int size =0;
        int k=0;
        Node temp = head;

        while(temp!=null){
            ++size;
            temp = temp.Next;
        }



        int arr[] = new int[size];

        temp = head;

        while(temp!=null){
            arr[k++]= temp.value;
            temp = temp.Next;
        }




        int low =0;
        int high =0;

        while(high<arr.length){

            for(int i =1; i<m; i++){
                high++;
            }
            if(high<arr.length){
                change(arr,low,high);
                low = ++high;
            }
        }


        if(low!=arr.length){
            change(arr,low,arr.length-1);
        }
        for (int ele: arr) System.out.print(ele+" ");

        k=0;
        temp =head;

        while(temp!=null){
            temp.value =arr[k++];
            temp = temp.Next;
        }

        return head;
    }

    public static long multiplyTwoLists(Node first, Node second) {

        Node temp = first;

        long a = 0;

        while(temp!=null){
            a = a*10+temp.value;
            temp= temp.Next;
        }

        System.out.println(a);
        temp = second;
        long b= 0;

        while(temp!=null){
            b = b*10+temp.value;
            temp= temp.Next;
        }
        System.out.println(b);

        long ans = a*b%1000000007;
        System.out.println(ans);
        return ans;
    }


    public static void main(String[] args) {
        meriKhudKiLinkLIst linkLIst1 = new meriKhudKiLinkLIst();

        linkLIst1.add(1);
        Node fisrt  = linkLIst1.head;
        linkLIst1.add(0);
        linkLIst1.add(0);

        meriKhudKiLinkLIst linkLIst2 = new meriKhudKiLinkLIst();
        linkLIst2.add(1);
        Node second = linkLIst2.head;
        linkLIst2.add(0);

        multiplyTwoLists(fisrt,second);





    }
}
