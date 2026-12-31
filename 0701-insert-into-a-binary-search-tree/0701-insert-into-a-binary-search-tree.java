
class Solution {
    public static TreeNode check(TreeNode root,int val){
        if(root.val>val){
            if(root.left==null){
                root.left=new TreeNode(val);
                return root;
            }
            return check(root.left,val);
        }
        else{
            if(root.right==null){
                root.right=new TreeNode(val);
                return root;
            }
            return check(root.right,val);
            
        }
    
    }
    public TreeNode insertIntoBST(TreeNode root, int val) {
        TreeNode newnode=new TreeNode(val);
        if(root==null){
            return newnode;
        }

        check(root,val);
       

        return root;

        
    }
}