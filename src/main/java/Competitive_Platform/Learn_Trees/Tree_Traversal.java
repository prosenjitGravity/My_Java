package Competitive_Platform.Learn_Trees;
class TreeNode{
    int data;
    TreeNode left,right;

    TreeNode(int data){
        this.data=data;
        this.left = null;
        this.right = null;
    }
}


public class Tree_Traversal {
    TreeNode root;
    Tree_Traversal(){
        root=null;
    }

    TreeNode insert(TreeNode root, int data){
        if (root == null) {
            root = new TreeNode(data);
            return root;
        }
        if (data < root.data)
            root.left = insert(root.left, data);
        else if (data > root.data)
            root.right = insert(root.right, data);

        return root;
    }
    public void print(TreeNode root){
        if (root != null) {
            print(root.left);
            System.out.print(root.data + " ");
            print(root.right);
        }
    }

    public static void main(String[] args) {
        Tree_Traversal treeTraversal = new Tree_Traversal();
        treeTraversal.root = treeTraversal.insert(treeTraversal.root, 50);

        treeTraversal.insert(treeTraversal.root,10);
        treeTraversal.insert(treeTraversal.root,200);
        treeTraversal.insert(treeTraversal.root,30);
        treeTraversal.insert(treeTraversal.root,40);
        System.out.println("start printing...");
        treeTraversal.print(treeTraversal.root);
        System.out.println("end printing");

    }
}
