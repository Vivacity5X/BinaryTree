package anything;

import java.util.*;

public class Main {
    static class Node{
        int data;
        Node right;
        Node left;
        Node(int data){
            this.data=data;
            this.right=null;
            this.left=null;
        }
    }
    static class BTree{
        static int idx=-1;
        public static Node BuildTree(int [] nodes){
            idx++;
            if(nodes[idx]==-1){
                return null;
            }
            Node newNode=new Node(nodes[idx]);
            newNode.left=BuildTree(nodes);
            newNode.right=BuildTree(nodes);
            return newNode;
        }
        public static void preorder(Node root){
            if(root==null){
                return;
            }
            System.out.print(root.data+" ");
            preorder(root.left);
            preorder(root.right);

        }
        public static void inorder(Node root){
            if(root==null){
                return;
            }
            inorder(root.left);
            System.out.print(root.data+" ");
            inorder(root.right);
        }
        public static void postorder(Node root){
            if(root==null){
                return;
            }
            postorder(root.left);
            postorder(root.right);
            System.out.print(root.data+" ");
        }
        public static void lorder(Node root){
            Queue<Node> q=new LinkedList<>();
            if(root==null){
                return;
            }
            q.add(root);
            q.add(null);
            while(!q.isEmpty()){
                Node d=q.remove();
                if(d==null){
                    System.out.println();
                    if(q.isEmpty()){
                        break;
                    }else{
                        q.add(null);
                    }
                }else{
                    System.out.print(d.data+" ");
                    if(d.left!=null){
                        q.add(d.left);

                    }
                    if(d.right!=null){
                        q.add(d.right);
                    }
                }
            }

        }
        public static int height(Node root){
            if(root==null){
                return 0;
            }
            int hl=height(root.left);
            int hr=height(root.right);
            int h=Math.max(hl,hr)+1;
            return h;
        }
        public static int count(Node root){
            if(root==null){
                return 0;
            }
            int cl=count(root.left);
            int cr=count(root.right);
            int c=cl+cr+1;
            return c;
        }
        public static int sum(Node root){
            if(root==null){
                return 0;
            }

            int lsum=sum(root.left);
            int rsum=sum(root.right);
            int total=lsum+rsum+root.data;

            return total;
        }

    }
    public static void main(String[] args) {
        int[] nodes={1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};
        System.out.println("Binary Trees");
        BTree tree=new BTree();
        Node root=tree.BuildTree(nodes);
        tree.preorder(root);
        System.out.println();
        tree.inorder(root);
        System.out.println();
        tree.postorder(root);
        System.out.println();
        tree.lorder(root);
        System.out.println("Height : ");
        int x=tree.height(root);
        System.out.println(x);
        System.out.println("No. of Nodes : ");
        int y=tree.count(root);
        System.out.println(y);
        System.out.println("Sum of Nodes : ");
        int z=tree.sum(root);
        System.out.println(z);


    }

}
