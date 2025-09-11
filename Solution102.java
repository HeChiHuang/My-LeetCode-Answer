package Solutions;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class Solution102 {

    public List<List<Integer>> levelOrder(TreeNode root){
       List<List<Integer>> res = new ArrayList<>();

       if(root == null)return res;

       Queue<TreeNode> queue = new LinkedList<>();
       queue.offer(root);

       while (!queue.isEmpty()){
           List<Integer> currentLevel = new ArrayList<>();
           int len = queue.size();

           while (len > 0){
               TreeNode node = queue.poll();
               currentLevel.add(node.val);

               if (node.left != null)queue.offer(node.left);
               if (node.right != null)queue.offer(node.right);
               len--;
           }
           /*KEY STEP:
           This block handle tree level by level,
           1.Extract each node from the queue ande record its value.
           2.Add its children to the queue in left-to-right order.
           3.When length reaches 0,all nodes of current level are processed.
           4.The queue contain all nodes of next level now.
           5.Using queue size as new length ensures accurate level separations
           */

           res.add(currentLevel);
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
