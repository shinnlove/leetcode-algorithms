package com.shinnlove.springall.algorithm.leetcode.tree_05.paths;

import com.shinnlove.springall.algorithm.leetcode.support.*;
import java.math.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.time.*;
import java.time.temporal.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;

/**
 * LeetCode 979 · 在二叉树中分配硬币 / Distribute Coins in Binary Tree · Medium
 * 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #566
 * https://leetcode.cn/problems/distribute-coins-in-binary-tree/
 * DFS、广度优先搜索、迭代 DFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0979.Distribute%20Coins%20in%20Binary%20Tree/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/distribute-coins-in-binary-tree.md
 */
public class LT0979DistributeCoinsInBinaryTree {
    /**
     * 解法 1 · DFS
     * 边上流过一枚金币计一次移动，使每结点恰有一枚。全局规划路径复杂，但子树的盈亏必须经过根边：超载量 $=\text{子树金币}-\text{结点数}$，其绝对值即经过该边的次数。DFS 累加左右超载的绝对值并向上返回。 我们定义一个函数 $dfs(node)$，表示以 $node$ 为根节点的子树中，金币的超载量，即金币的数量减去节点数。如果 $dfs(node)$ 为正数，表示该子树中金币的数量多于节点数，需要将多余的金币移出该子树；如果 $dfs(node)$ 为负数，表示该子树中金币的数量少于节点数，需要将不足的金币移入该子树。 在函数 $dfs(node)$ 中，我们首先遍历左右子树，获得左右子树的金币超载量 $left$ 和 $right$。那么当前移动的次数需要加上 $|left| + |right|$，即将左右子树中的金币移动到当前节点。然后，我们返回整个子树的金币超载量，即 $left + right + node.val - 1$。
     * 时间复杂度 O(n)，空间复杂度 O(h)。其中 n 和 h 分别是二叉树的节点数和高度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0979.Distribute%20Coins%20in%20Binary%20Tree/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int ans;

            public int distributeCoins(TreeNode root) {
                // 边上流过一枚金币计一次移动，使每结点恰有一枚。全局规划路径复杂，但子树的盈亏必须经过根边：超载量 =子树金币-结点数，其绝对值即经过该边的次数。DFS 累加左右超载的绝对值并向上返回。
                dfs(root);
                return ans;
            }

            private int dfs(TreeNode root) {
                if (root == null) {
                    return 0;
                }
                int left = dfs(root.left);
                int right = dfs(root.right);
                ans += Math.abs(left) + Math.abs(right);
                return left + right + root.val - 1;
            }
        }
    }

    /**
     * 解法 2 · 广度优先搜索
     * We can avoid recursion by using BFS to collect nodes level by level, then processing them in reverse order (leaves first). For each node, we transfer its extra coins (`val - 1`) to its parent and count the moves. Processing in reverse BFS order ensures children are handled before their parents, mimicking the post-order behavior of DFS.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/distribute-coins-in-binary-tree.md
     */
    public static class Method2 {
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
        public static class Solution {
            public int distributeCoins(TreeNode root) {
                int res = 0;
                Queue<TreeNode> q = new LinkedList<>();
                Map<TreeNode, TreeNode> parentMap = new HashMap<>();
                List<TreeNode> nodes = new ArrayList<>();

                q.offer(root);
                while (!q.isEmpty()) {
                    // 从队首取出待扩展状态；新发现的状态从队尾加入。
                    TreeNode node = q.poll();
                    nodes.add(node);
                    if (node.left != null) {
                        parentMap.put(node.left, node);
                        q.offer(node.left);
                    }
                    if (node.right != null) {
                        parentMap.put(node.right, node);
                        q.offer(node.right);
                    }
                }

                for (int i = nodes.size() - 1; i >= 0; i--) {
                    TreeNode node = nodes.get(i);
                    if (parentMap.containsKey(node)) {
                        TreeNode parent = parentMap.get(node);
                        parent.val += node.val - 1;
                        res += Math.abs(node.val - 1);
                    }
                }

                return res;
            }
        }
    }

    /**
     * 解法 3 · 迭代 DFS
     * This approach simulates recursive DFS using an explicit stack. We use a `visit` set to distinguish between the first visit (when we push children) and the second visit (when we process the node after its children are done). On the second visit, we accumulate coins from children, compute the extra coins, and add the absolute value to our result.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/distribute-coins-in-binary-tree.md
     */
    public static class Method3 {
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
        public static class Solution {
            public int distributeCoins(TreeNode root) {
                Stack<TreeNode> stack = new Stack<>();
                Set<TreeNode> visit = new HashSet<>();
                stack.push(root);
                int res = 0;

                while (!stack.isEmpty()) {
                    TreeNode node = stack.pop();

                    if (!visit.contains(node)) {
                        stack.push(node);
                        visit.add(node);

                        if (node.right != null) {
                            stack.push(node.right);
                        }
                        if (node.left != null) {
                            stack.push(node.left);
                        }
                    } else {
                        if (node.left != null) {
                            node.val += node.left.val;
                        }
                        if (node.right != null) {
                            node.val += node.right.val;
                        }

                        node.val -= 1;
                        res += Math.abs(node.val);
                        visit.remove(node);
                    }
                }

                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(979, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":979,\"name\":\"distributeCoins\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,0,0]],\"expected\":2},{\"inputs\":[[0,3,0]],\"expected\":3}]}";
}
