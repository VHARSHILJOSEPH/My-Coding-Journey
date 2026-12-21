class Solution {
    public void dfs(TreeNode node, int level, List<List<Integer>> ans) {
        if (node == null) return;

        // Create a new sublist when visiting a level for the first time
        if (ans.size() == level) {
            ans.add(new ArrayList<>());
        }

        // Add the current node's value to its level list
        ans.get(level).add(node.val);

        // Recurse for left and right children at the next depth level
        dfs(node.left, level + 1, ans);
        dfs(node.right, level + 1, ans);
    }

    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> ans = new ArrayList<>();
        dfs(root, 0, ans);
        return ans;
    }
}
