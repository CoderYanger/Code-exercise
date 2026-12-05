/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: CoderYanger
 * Date: 2026-09-21
 * Time: 20:50
 */

import javax.swing.tree.TreeNode;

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
    //2265. 统计值等于子树平均值的节点数
    private int cnt=0;
    public int averageOfSubtree(TreeNode root) {
        dfs(root);
        return cnt;
    }
    //返回节点的及其子树节点值的和+节点数
    private int[] dfs(TreeNode node){
        if(node==null) return new int[]{0,0};
        int[] left=dfs(node.left);//递归计算左子树的信息
        int[] right=dfs(node.right);//递归计算右子树的信息
        int sum=left[0]+right[0]+node.val;//node子树节点值之和
        int size=left[1]+right[1]+1;//node子树节点个数
        if(node.val==sum/size) cnt++;//题目要求向下取整
        return new int[]{sum,size};
    }
}
