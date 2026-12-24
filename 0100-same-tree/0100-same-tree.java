class Solution {

    public static boolean check(TreeNode p, TreeNode q) {

        
        if(p == null && q == null) {
            return true;
        }

        if(p == null || q == null) {
            return false;
        }

        if(p.val != q.val) {
            return false;
        }

        if((p.left == null && q.left != null) ||
           (p.left != null && q.left == null) ||
           (p.right == null && q.right != null) ||
           (p.right != null && q.right == null)) {
            return false;
        }

        return check(p.left, q.left) &&
               check(p.right, q.right);
    }

    public boolean isSameTree(TreeNode p, TreeNode q) {

        if(p == null && q == null) {
            return true;
        }

        if(p == null || q == null) {
            return false;
        }

        return check(p, q);
    }
}