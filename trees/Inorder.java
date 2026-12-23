import java.util.*;
// LeetCode 94. Inorder Traversal — DFS O(n)
public class Inorder{public List<Integer>inorder(TreeNode r){List<Integer>o=new ArrayList<>();dfs(r,o);return o;}void dfs(TreeNode r,List<Integer>o){if(r==null)return;dfs(r.left,o);o.add(r.val);dfs(r.right,o);}}
