package Trees;

import com.sun.source.tree.Tree;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class TreeImpl {


    static class TreeNode{
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int data){
            this.val = data;
        }
    }

//       1
//  2.       3
//4.  5    n   6

    // height of tree - 2 [max no of edges from root to leaf]
    // depth of a particular ndoe 5 -> 2

    //Node-> left->right
    public static void preOrderTraversal(TreeNode root){
        if(root == null){
            return;
        }

        System.out.print(root.val+" ");
        preOrderTraversal(root.left);
        preOrderTraversal(root.right);
    }

    public static void inOrderTraversal(TreeNode root){
        if(root == null){
            return;
        }

        inOrderTraversal(root.left);
        System.out.print(root.val+" ");
        inOrderTraversal(root.right);
    }

    public static void postOrderTraversal(TreeNode root){
        if(root == null){
            return;
        }

        postOrderTraversal(root.left);
        postOrderTraversal(root.right);
        System.out.print(root.val+" ");
    }



    //       1
    //     2.     3
    //.  4.   5. n.  6
    //.
    //
    //

    // 4 5 2  6 3     1


    public static List<List<Integer>> levelOrderTraversal(TreeNode root){
        List<List<Integer>> result = new ArrayList<>();

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        while(!queue.isEmpty()){
            int size = queue.size();// 3
            List<Integer> level = new ArrayList<>();
            for(int i=0;i<size;i++){
                TreeNode node = queue.poll();
                level.add(node.val);
                if(node.left !=null){
                    queue.add(node.left);
                }
                if(node.right !=null){
                    queue.add(node.right);
                }
            }
            result.add(level);
        }
        return result;
    }

    public static List<Integer> rightView(TreeNode root){
        List<Integer> result = new ArrayList<>();

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        while(!queue.isEmpty()){
            int size = queue.size();// 3
            for(int i=0;i<size;i++){ //current level
                TreeNode node = queue.poll();
                if(i==size-1){
                    result.add(node.val); // visible at the right side
                }
                if(node.left !=null){
                    queue.add(node.left);
                }
                if(node.right !=null){
                    queue.add(node.right);
                }
            }
        }
        return result;
    }

    public static List<Integer> leftView(TreeNode root){
        List<Integer> result = new ArrayList<>();

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        while(!queue.isEmpty()){
            int size = queue.size();// 3
            for(int i=0;i<size;i++){ //current level
                TreeNode node = queue.poll();
                if(i==0){
                    result.add(node.val); // visible at the right side
                }
                if(node.left !=null){
                    queue.add(node.left);
                }
                if(node.right !=null){
                    queue.add(node.right);
                }
            }
        }
        return result;
    }

    //.  1
    // 2.   3
    //4 5. n. 6

    // queue  =

    //list2 = 4  5 6
//       1. 1
    //    1
    //  2    3
    //4   5 n   6
//. n
    // nodes
    public static int height(TreeNode root){
        if(root == null){
            return 0;
        }

        int lh = height(root.left);
        int rh = height(root.right);
        return 1 + Math.max(lh,rh);
    }

    // 4

    // edges
    public static int height2(TreeNode root){
        if(root == null){
            return -1;
        }

        int lh = height2(root.left);
        int rh = height2(root.right);
        return 1 + Math.max(lh,rh);
    }

    //        node
    //   n1          n2

    //  1
    //

    static int diameter = 0;//4
    public static int diameter(TreeNode root){
        if(root == null){
            return 0;
        }

        int lh = diameter(root.left);
        int rh = diameter(root.right);
        int currentDiaThroughThisNode = lh+rh;
        diameter = Math.max(diameter,currentDiaThroughThisNode);// extra line added in the height code
        return 1 + Math.max(lh,rh);
    }

    //     [2] 1[2]
    //.
    //

    // dia = 4

    //        2. 2
    // //       1
    //    //  2    3
    //    //4   5 n   6
//       n   n


    public static TreeNode lca(TreeNode root, TreeNode p, TreeNode q){

        // found nothing
        if(root == null){
            return null;
        }

        // found 1 of the target node
        if(root == p || root ==q){
            return root;
        }

        TreeNode left = lca(root.left,p,q); // 1
        TreeNode right = lca(root.right,p,q); // null

        if(left!=null && right!=null){
            return root; // answer
        }
         if(left!=null){
             return left;
         }
         return right;
    }

    //.        [4]1[3]
    //

    // -1000     root     +1000

    public static boolean isBST(TreeNode root){
        return validate(root, Integer.MIN_VALUE , Integer.MAX_VALUE);
    }

    // NLR
    private static boolean validate(TreeNode root, int min, int max) {
        if (root == null) {
            return true;
        }

        if (root.val <= min || root.val >= max) {
            return false; // this element is not in the correct postion ,
        }

        return validate(root.left, min, root.val) && validate(root.right, root.val, max);
    }

    //             5[--1000,1000]
    //        true       true
    //                  true  true

    static void main() {

        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);

        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);

        root.right.right = new TreeNode(6);

        preOrderTraversal(root);
        System.out.println();
        inOrderTraversal(root);
        System.out.println();
        postOrderTraversal(root);
        System.out.println();
        List<List<Integer>> levels = levelOrderTraversal(root);

        for(List<Integer> level : levels){
            System.out.println(level);
        }


        List<Integer> rightSideView = rightView(root);
        System.out.println(rightSideView);

        List<Integer> leftSideView = leftView(root);
        System.out.println(leftSideView);


        System.out.println(height(root));
        System.out.println(height2(root));
        diameter(root);
        System.out.println(diameter);

        //.  1
        // 2.   3
        //4 5. n. 6

        System.out.println(lca(root, root.left,root.left.right).val);

        System.out.println(isBST(root));
        // 1
        // 23
        //456

        // Queue ->

        // 1 2 3 4 5 6

    }
}

// Tree traversals


// top view
// bottom view
// diagnal view