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
    public TreeNode reverseOddLevels(TreeNode root) {
        if(root==null){
            return null;
        }
        Queue<TreeNode> queue= new LinkedList<>();
        queue.offer(root);
        int levelN=0;
        while(!queue.isEmpty()){
            int size= queue.size();
            List<TreeNode> level= new ArrayList<>();
            for(int i=0;i<size;i++){
                TreeNode curr= queue.poll();

                if(curr.left!=null){
                    queue.offer(curr.left);
                }

                if(curr.right!=null){
                    queue.offer(curr.right);
                }

                level.add(curr);
            }
            if(levelN%2==1){
                int i=0;
                int j=level.size()-1;

                while(i<j){
                   
                   
                   int temp = level.get(i).val;
                    level.get(i).val = level.get(j).val;
                    level.get(j).val = temp;

                    i++;
                    j--;
                }
            }

           levelN++;
        }

        return root;
    }


}