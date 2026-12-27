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
    public List<Double> averageOfLevels(TreeNode root) {


         if(root==null){
            return new ArrayList<>() ;
        }
        
        List<Double> ans=new ArrayList<>();
       
        Queue<TreeNode> q=new LinkedList<>();
        
        
        q.offer(root);
        int idx=0;
        while(!q.isEmpty()){
            int size=q.size();
            double sum=0.0;
           

            for(int i=0;i<size;i++){
                TreeNode curr=q.poll();
                idx++;
                sum+=curr.val;
                if(curr.left!=null){
                    q.offer(curr.left);
                }
                if(curr.right!=null){
                    q.offer(curr.right);
                }
            }
            Double avg= sum/idx;
            idx=0;
           
           

            ans.add(avg);
            
          
        }
        return ans;

        
    }
}