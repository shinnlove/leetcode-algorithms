package com.shinnlove.springall.algorithm.leetcode.tree_05.traversal;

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
 * LeetCode 662 · 二叉树最大宽度 / Maximum Width of Binary Tree · Medium
 * 配套笔记  ../LT_0662_二叉树与多叉树_二叉树最大宽度.md
 * 用完全二叉树编号求宽度，每层归一化避免溢出。
 * 手算样例 1（参数列表 → 参考结果）  [[1,3,2,5,3,null,9]] → 4
 * 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #260
 * https://leetcode.cn/problems/maximum-width-of-binary-tree/
 * BFS、DFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0662.Maximum%20Width%20of%20Binary%20Tree/README.md
 */
public class LT0662MaximumWidthOfBinaryTree {
    /**
     * 解法 1 · BFS
     * 层宽定义为该层最左到最右编号之差加一，中间空位也算。只存节点无法看到空洞。 给根编号 $1$，左孩子 $i\ll 1$、右孩子 $i\ll 1|1$。BFS 一层内队尾编号减队首再加一，取全局最大。 对节点进行编号，初始根节点编号为 $1$。 对于一个编号为 `i` 的节点，它的左节点编号为 `i<<1`，右节点编号为 `i<<1|1`。 采用 BFS 进行层序遍历，求每层的宽度时，用该层的最大节点编号减去最小节点编号再加一即可。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0662.Maximum%20Width%20of%20Binary%20Tree/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int widthOfBinaryTree(TreeNode root) {
                // 层宽定义为该层最左到最右编号之差加一，中间空位也算。只存节点无法看到空洞。 给根编号 1，左孩子 i\ll 1、右孩子 i\ll 1|1。BFS 一层内队尾编号减队首再加一，取全局最大。
                Deque<Pair<TreeNode, Integer>> q = new ArrayDeque<>();
                q.offer(new Pair<>(root, 1));
                int ans = 0;
                while (!q.isEmpty()) {
                    // 样例 1 中，观察本行执行后 ans 的变化（节选）  1 → 2 → 4。
                    ans = Math.max(ans, q.peekLast().getValue() - q.peekFirst().getValue() + 1);
                    // 固定本层节点数量，新入队的节点留到下一层处理。
                    for (int n = q.size(); n > 0; --n) {
                        Pair<TreeNode, Integer> p = q.pollFirst();
                        root = p.getKey();
                        int i = p.getValue();
                        if (root.left != null) {
                            q.offer(new Pair<>(root.left, i << 1));
                        }
                        if (root.right != null) {
                            q.offer(new Pair<>(root.right, i << 1 | 1));
                        }
                    }
                }
                return ans;
            }
        }

        public static class Pair<K,V> {
            private final K key; private final V value;
            public Pair(K key,V value) { this.key=key;this.value=value; }
            public K getKey() { return key; }
            public V getValue() { return value; }
            public boolean equals(Object o) { if (!(o instanceof Pair)) return false; Pair<?,?> p=(Pair<?,?>)o; return Objects.equals(key,p.key)&&Objects.equals(value,p.value); }
            public int hashCode() { return Objects.hash(key,value); }
        }
    }

    /**
     * 解法 2 · DFS
     * BFS 要队列。DFS 记下每层第一次访问的编号，之后用当前编号减该值加一更新答案，编号规则相同。 定义 `dfs(root, depth, i)` 表示从深度为 `depth`，且编号为 `i` 的节点 `root` 开始往下搜索。记录每一层最先访问到的节点的编号。访问到当前层其它节点时，求当前节点编号与当前层最小编号的差再加一，更新当前层的最大宽度。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0662.Maximum%20Width%20of%20Binary%20Tree/README.md
     */
    public static class Method2 {
        public static class Solution {
            private int ans = 1;
            private List<Integer> t = new ArrayList<>();

            public int widthOfBinaryTree(TreeNode root) {
                // BFS 要队列。DFS 记下每层第一次访问的编号，之后用当前编号减该值加一更新答案，编号规则相同。
                dfs(root, 0, 1);
                return ans;
            }

            private void dfs(TreeNode root, int depth, int i) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return;
                }
                if (t.size() == depth) {
                    t.add(i);
                } else {
                    // 2. ans 是滚动维护的历史最大值。新候选 i - t.get(depth) + 1 不能改进时保留原值。
                    ans = Math.max(ans, i - t.get(depth) + 1);
                }
                // 3. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                dfs(root.left, depth + 1, i << 1);
                dfs(root.right, depth + 1, i << 1 | 1);
            }
        }
    }


    /**
     * 解法 3 · 广度优先搜索 (优化)
     * Position numbers can grow large in deep skewed trees, potentially causing overflow. To prevent this, we normalize positions at each level by subtracting the starting position of that level. This keeps the numbers small while still correctly computing the width as the difference between the rightmost and leftmost positions on each level.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-width-of-binary-tree.md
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
            public int widthOfBinaryTree(TreeNode root) {
                int res = 0;
                Queue<Pair<TreeNode, Integer>> q = new LinkedList<>();
                q.offer(new Pair<>(root, 0));

                while (!q.isEmpty()) {
                    int start = q.peek().getValue();
                    for (int i = q.size(); i > 0; i--) {
                        Pair<TreeNode, Integer> pair = q.poll();
                        // 1. 样例 1 中，观察本行执行后 node 的变化（节选）  树节点(1) → 树节点(3) → 树节点(2) → 树节点(5)。
                        TreeNode node = pair.getKey();
                        int num = pair.getValue() - start;

                        // 2. res 是滚动维护的历史最大值。新候选 num + 1 不能改进时保留原值。
                        res = Math.max(res, num + 1);
                        if (node.left != null) {
                            q.offer(new Pair<>(node.left, 2 * num));
                        }
                        if (node.right != null) {
                            q.offer(new Pair<>(node.right, 2 * num + 1));
                        }
                    }
                }

                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(662, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":662,\"name\":\"widthOfBinaryTree\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,3,2,5,3,null,9]],\"expected\":4},{\"inputs\":[[1,3,2,5,null,null,9,6,null,7]],\"expected\":7},{\"inputs\":[[1,3,2,5]],\"expected\":2}]}";
}
