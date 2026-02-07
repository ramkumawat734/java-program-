package Treees;

import LinkList.Node;

class  TreeNode{
    TreeNode left;
    TreeNode right;
    int val;

    TreeNode(int val){
        this.val = val;
    }
}

public class BinaryTree {

    public  static  void  display(TreeNode root){

        if (root!=null) System.out.print(root.val+" ");


        TreeNode left = root.left;
        TreeNode right = root.right;

        if (left==null || right==null){
            if (left!=null) System.out.print(left.val+" ");
            if (right!=null) System.out.print(right.val+" ");
            return;
        }

        display(left);
        display(right);

    }


    public  static  int sum(TreeNode root){
        if (root==null)return 0;
        int sum = root.val+sum(root.left)+sum(root.right);
        return sum;
    }

//    public  static  int Product(TreeNode root){
//        if (root==null)return 1;
//
//        if (root.val!=0 && root.left.val!=0 && root.right.val!=0){
//            return root.val*Product(root.left)*Product(root.right);
//        }
//        else if ()
//
//        else return 1;
//
//    }


    public static int count(TreeNode root, int c) {
//        if (root == null) return 0;
        if (root.left == null && root.right == null) {
            System.out.println(c);
            ++c;
            return 0;
        }

        int x = count(root.left, c) + count(root.right, c);
        return c;
    }

    public  static  int mx(TreeNode root){

        if (root==null)return 0;

      int a = Math.max(root.val,mx(root.left));
      int b = Math.max(a,mx(root.right));
      int mx = Math.max(a,b);

      return mx;

    }

   public  static  void invert(TreeNode root){
        if (root==null)return;

        TreeNode temp = root.left;
         root.left = root.right;
         root.right  = temp;

         invert(root.left);
         invert(root.right);

   }


   

    public static void main(String[] args) {

        TreeNode a = new TreeNode(1);
        TreeNode b = new TreeNode(4);
        TreeNode c = new TreeNode(0);
        TreeNode d = new TreeNode(40);
        TreeNode e = new TreeNode(0);
        TreeNode f = new TreeNode(99);



        a.left = b;
        a.right = c;
        b.left = d;
        b.right=e;
        c.right = f;
         invert(a);

        display(a);



    }
}
