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
    public boolean isCousins(TreeNode root, int x, int y) {
        if(root==null){
            return false;
        }

        Queue<TreeNode> queue= new LinkedList<>();
        queue.offer(root);

        int child=0;
        while(!queue.isEmpty()){

            int size= queue.size();
            for(int i=0;i<size;i++){
                TreeNode node= queue.poll();
                int sameParent=0;
                if(node.left!=null){
                    if(node.left.val==x||node.left.val==y){
                        sameParent++;
                        child++;
                    }
                    queue.offer(node.left);
                }

                if(node.right!=null){
                    if(node.right.val==x||node.right.val==y){
                        sameParent++;
                        child++;
                    }
                    queue.offer(node.right);
                }

                if(sameParent==2){
                    return false;
                }

            }

            if(child==2){
                return true;
            }

            if(child==1){
                return false;
            }

        }

        return false;
    }
}