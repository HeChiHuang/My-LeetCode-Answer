package Solutions;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class Solution102 {

    public List<List<Integer>> levelOrder(TreeNode root){
       List<List<Integer>> res = new ArrayList<>();

       if(root == null)return null;

       Queue<TreeNode> queue = new LinkedList<>();
       queue.offer(root);
       while(!queue.isEmpty()){
           List<Integer> itemList = new ArrayList<>();
           int len = queue.size();

           while (len > 0){
               TreeNode node = queue.poll();
               itemList.add(node.val);

               if(node.left != null) queue.offer(node.left);
               if (node.right != null)queue.offer(node.right);
               len--;
           }

           res.add(itemList);
       }

       return res;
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
