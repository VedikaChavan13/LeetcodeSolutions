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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> result= new ArrayList<>();

        if(root==null){
            return result;
        }

        Queue<TreeNode> queue= new LinkedList<>();

        //Added the root to queue 
        queue.offer(root);
        int level=0;
        while(!queue.isEmpty()){
            int size=queue.size();
            List<Integer> currLevel= new ArrayList<>();
           
            for(int i=0;i<size;i++){
                TreeNode node= queue.poll();
                if(level%2==0){
                    currLevel.add(node.val);
                }else{
                    currLevel.add(0,node.val);
                }

                if(node.left!=null){
                    queue.offer(node.left);
                }
                if(node.right!=null){
                    queue.offer(node.right);
                }
            }
            level++;
            result.add(currLevel);

        }

        return result;
    }
}