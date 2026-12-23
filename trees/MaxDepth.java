// LeetCode 104. Maximum Depth of Binary Tree — DFS O(n)
class TreeNode{int val;TreeNode left,right;TreeNode(int v){val=v;}}
public class MaxDepth{public int maxDepth(TreeNode r){return r==null?0:1+Math.max(maxDepth(r.left),maxDepth(r.right));}}
