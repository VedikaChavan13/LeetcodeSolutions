/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public boolean isSymmetric(TreeNode root) {
        
        if(root==null){
            return true;
        }


        Queue<TreeNode> leftSub= new LinkedList<>();
        Queue<TreeNode> rightSub= new LinkedList<>();

        leftSub.add(root.left);
        rightSub.add(root.right);

        while(!leftSub.isEmpty() && !rightSub.isEmpty()){

            TreeNode leftVal= leftSub.poll();
            TreeNode rightVal= rightSub.poll();

            if(leftVal==null && rightVal==null) continue;

            if(leftVal==null || rightVal==null) return false;

            if(leftVal.val!= rightVal.val) return false;


            leftSub.add(leftVal.left);
            leftSub.add(leftVal.right);

            rightSub.add(rightVal.right);
            rightSub.add(rightVal.left);


        }

        return true;




    }



}