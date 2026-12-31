
class Solution {

    int max = Integer.MIN_VALUE;

    public int count(TreeNode root) {
        if (root == null) {
            return 0;
        }

        int left = Math.max(0, count(root.left));
        int right = Math.max(0, count(root.right));

        int ans = root.val + left + right;

        max = Math.max(ans, max);

        return root.val + Math.max(left, right);
    }

    public int maxPathSum(TreeNode root) {

        count(root);

        return max;
    }
}
