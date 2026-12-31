
class Solution {

    public static TreeNode check(TreeNode root) {
        while (root.right != null) {
            root = root.right;
        }
        return root;
    }

    public TreeNode deleteNode(TreeNode root, int key) {

        if (root == null) {
            return null;
        }

        if (root.val == key) {

      
            if (root.left == null && root.right == null) {
                return null;
            }

          
            if (root.left == null) {
                return root.right;
            }

       
            if (root.right == null) {
                return root.left;
            }

          
            TreeNode next = check(root.left);

            root.val = next.val;

            root.left = deleteNode(root.left, next.val);

        }
        else if (root.val > key) {
            root.left = deleteNode(root.left, key);
        }
        else {
            root.right = deleteNode(root.right, key);
        }

        return root;
    }
}
