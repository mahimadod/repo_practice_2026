package TreeNode;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

class TreeNode {
    int val;
    TreeNode left, right;

    TreeNode(int val) {
        this.val = val;
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);

        inorder(root);
    }
    //left->root->right
    static void inorder(TreeNode root) {
        if (root == null) return;

        Stack<TreeNode> stack = new Stack<>();
        TreeNode curr = root;
        while (!stack.isEmpty() || curr != null) {
            //reach the leftmost element
            while (curr != null) {
                stack.push(curr);
                curr = curr.left;
            }
            //process the current at the top of the stack
            curr = stack.pop();
            System.out.println(curr.val);

            //move to the right child and repeat the process
            curr = curr.right;
        }
    }

    static void inorderRecursive(TreeNode root) {
        if(root==null)return;
        inorderRecursive(root.left);
        System.out.println(root.val);
        inorderRecursive(root.right);
    }

    //root -> left -> right
    static void preOrder(TreeNode root){
        if(root==null)return;
        Stack<TreeNode> stack=new Stack<>();
        stack.push(root);

        while(!stack.isEmpty()){
            TreeNode curr=stack.pop();

            System.out.println(curr.val);
            if(curr.right!=null) stack.push(curr.right);
            if(curr.left!=null) stack.push(curr.left);
        }
    }

    static void preOrderRecursive(TreeNode root){
        if(root==null)return;
        System.out.println(root.val);
        preOrderRecursive(root.left);
        preOrderRecursive(root.right);
    }

    //left -> right -> root
    static void postOrder(TreeNode root){
        Stack<TreeNode> stack=new Stack<>();
        TreeNode curr=root;
        TreeNode lastVisited=null;

        while(curr!=null || !stack.isEmpty()){
            if(curr!=null){
                //push and move to the next left child
                stack.push(curr);
                curr=curr.left;
            }else{
                TreeNode peekNode=stack.peek();
                //if right child exists and traversing from left child ,move right
                if(peekNode.right!=null && lastVisited!=peekNode.right){
                    curr=peekNode.right;
                }else{
                    //process the node
                    System.out.println(peekNode.val);
                    lastVisited=stack.pop();
                }
            }
        }
    }

    static void postOrderRecursive(TreeNode root){
        if(root==null)return;
        postOrderRecursive(root.left);
        postOrderRecursive(root.right);
        System.out.println(root.val);
    }

    static void levelOrder(TreeNode root){
        if(root==null)return;
        Queue<TreeNode> queue=new LinkedList<TreeNode>();
        queue.offer(root);
        while(!queue.isEmpty()){
            TreeNode curr=queue.poll();
            System.out.println(curr.val);
            if(curr.left!=null){
                queue.offer(curr.left);
            }
            if(curr.right!=null){
                queue.offer(curr.right);
            }
        }
    }

    //Height/depth of a binary tree.
    static int height(TreeNode root){
        if(root==null)return 0;
        return 1 + Math.max(height(root.left) , height(root.right));
    }

    // Check if a binary tree is balanced.
    boolean isBalanced(TreeNode root){
        if(root==null) return true;
        int left=height(root.left);
        int right=height(root.right);
        return Math.abs(right-left)<=1 && isBalanced(root.left) && isBalanced(root.right);
    }

    //Validate BST.
    boolean isValidBST(TreeNode root){
        if(root==null) return true;
        return validBSTCheck(root,Long.MIN_VALUE,Long.MAX_VALUE);
    }

    boolean validBSTCheck(TreeNode root,long min,long max){
        if(root==null)return true;
        return (min<root.val && max>root.val)
                && validBSTCheck(root.left,min,root.val)
                && validBSTCheck(root.right, root.val, max);
    }

    // Lowest Common Ancestor (LCA).
    TreeNode lca(TreeNode root, TreeNode p, TreeNode q){
        if(root==null)return null;
        if(root==p || root==q)return root;

        TreeNode left = lca(root.left, p, q);
        TreeNode right = lca(root.right, p, q);
        if(left != null && right != null) return root;
        return left != null ? left : right;
    }

    //Diameter of binary tree
    static int maxDiameter=0;
    static int diameter(TreeNode root){
        if(root==null)return 0;
        int left=diameter(root.left);
        int right=diameter(root.right);
        maxDiameter= Math.max(maxDiameter, left+right);
        return 1+ Math.max(left,right);
    }

    //Mirror/invert a binary tree.
    static TreeNode invertTree(TreeNode root){
        if(root==null)return null;

        TreeNode tmp= root.left;
        root.left= root.right;
        root.right=tmp;

        invertTree(root.left);
        invertTree(root.right);

        return root;
    }

    //Check if two trees are identical.
    boolean isIdentical(TreeNode p, TreeNode q){
        if(p==null && q==null){
            return true;
        }else if((p!=null && q==null)|| (p==null && q!=null)){
            return false;
        }
        return p.val==q.val && isIdentical(p.left,q.left) && isIdentical(p.right,q.right);
    }

    //
    String serialize(TreeNode root){
        StringBuilder str=new StringBuilder();
        serialize(root,str);
        return String.valueOf(str);
    }

    void serialize(TreeNode root,StringBuilder str){
        if(root==null){
            str.append("#");
            str.append(",");
        }else{
            str.append(root.val);
            str.append(",");
            serialize(root.left,str);
            serialize(root.right,str);
        }
    }

    TreeNode deserialize(String data){
        Queue<String> queue = new LinkedList<>(Arrays.asList(data.split(",")));
        return deserialize(queue);
    }

    TreeNode deserialize( Queue<String> queue){
        String val=queue.poll();
        if(val.equals("#")) return null;
        TreeNode node=new TreeNode(Integer.parseInt(val));
        node.left=deserialize(queue);
        node.right=deserialize(queue);
        return node;
    }


}
