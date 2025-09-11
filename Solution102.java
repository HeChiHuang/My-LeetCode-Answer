package Solutions;

public class Solution102 {

    public List<List<Integer>> levelOrder(TreeNode root){
       List<List<Integer>> res = new ArrayList<>();

       if(root == null)return null;

        int leftMax = diameterOfBinaryTree(root.left);
        int rightMax = diameterOfBinaryTree(root.right);
        int diameter = getDepth(root.left) + getDepth(root.right);

        return Math.max(diameter,Math.max(leftMax,rightMax));
    }
    public int getDepth(TreeNode root){
        if (root == null) return 0;
        return Math.max(getDepth(root.left),getDepth(root.right)) + 1;
    }

    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode() {
        }

        TreeNode(int val) {
            this.val = val;
        }

        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }
}
