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
 * LeetCode 951 · 翻转等价二叉树 / Flip Equivalent Binary Trees · Medium
 * 配套笔记  ../LT_0951_二叉树与多叉树_翻转等价二叉树.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5,6,null,null,null,7,8],[1,3,2,null,6,4,5,null,null,null,null,8,7]] → true
 * 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1566
 * https://leetcode.cn/problems/flip-equivalent-binary-trees/
 * 题解实现、广度优先搜索、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0951.Flip%20Equivalent%20Binary%20Trees/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/flip-equivalent-binary-trees.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/951.%20Flip%20Equivalent%20Binary%20Trees
 */
public class LT0951FlipEquivalentBinaryTrees {
    /**
     * 解法 1 · DFS
     * 判断两棵树能否通过翻转左右孩子变得相同。结点值唯一，规模不超过 $100$。根值必须相同；翻转只发生在某一结点的两个孩子之间，因此递归时允许“不翻”或“对调后再比”，两支有一支成立即可。
     * 题面各节点值唯一，对应子树按根值决定是否交换。匹配时间 O(n)，递归深度 O(h)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0951.Flip%20Equivalent%20Binary%20Trees/README.md
     */
    public static class Method1 {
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
            public boolean flipEquiv(TreeNode root1, TreeNode root2) {
                return dfs(root1, root2);
            }

            private boolean dfs(TreeNode root1, TreeNode root2) {
                if (root1 == root2 || (root1 == null && root2 == null)) {
                    return true;
                }
                // 1. 处理 root1 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root1 == null || root2 == null || root1.val != root2.val) {
                    return false;
                }
                // 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                return (dfs(root1.left, root2.left) && dfs(root1.right, root2.right))
                    || (dfs(root1.left, root2.right) && dfs(root1.right, root2.left));
            }
        }
    }

    /**
     * 解法 2 · 广度优先搜索
     * We can solve this iteratively using a queue to process node pairs level by level. For each pair of nodes, we check if their values match. Then we determine whether to compare children directly or in flipped order by checking which pairing makes the left children's values match.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/flip-equivalent-binary-trees.md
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
            public boolean flipEquiv(TreeNode root1, TreeNode root2) {
                Queue<TreeNode[]> q = new LinkedList<>();
                q.offer(new TreeNode[]{root1, root2});

                while (!q.isEmpty()) {
                    TreeNode[] pair = q.poll();
                    // 1. 样例 1 中，观察本行执行后 node1 的变化（节选）  树节点(1) → 树节点(2) → 树节点(3) → 树节点(4)。
                    TreeNode node1 = pair[0], node2 = pair[1];

                    // 2. 处理 node1 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                    if (node1 == null || node2 == null) {
                        if (node1 != node2) return false;
                        continue;
                    }

                    if (node1.val != node2.val) return false;

                    if ((node1.left != null && node2.left != null &&
                         node1.left.val == node2.left.val) ||
                        (node1.left == null && node2.left == null)) {
                        q.offer(new TreeNode[]{node1.left, node2.left});
                        q.offer(new TreeNode[]{node1.right, node2.right});
                    } else {
                        q.offer(new TreeNode[]{node1.left, node2.right});
                        q.offer(new TreeNode[]{node1.right, node2.left});
                    }
                }

                return true;
            }
        }
    }

    /**
     * 解法 3 · 逐项维护状态
     * 时间 O(n)，空间 O(h)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/951.%20Flip%20Equivalent%20Binary%20Trees
     */
    public static class Method3 {
        public static class Solution {
          public boolean flipEquiv(TreeNode root1, TreeNode root2) {
            // 1. 处理 root1 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if (root1 == null)
              return root2 == null;
            // 2. 处理 root2 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if (root2 == null)
              return root1 == null;
            if (root1.val != root2.val)
              return false;
            return //
                flipEquiv(root1.left, root2.left) && flipEquiv(root1.right, root2.right) ||
                flipEquiv(root1.left, root2.right) && flipEquiv(root1.right, root2.left);
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(951, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":951,\"name\":\"flipEquiv\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,4,5,6,null,null,null,7,8],[1,3,2,null,6,4,5,null,null,null,null,8,7]],\"expected\":true},{\"inputs\":[[],[]],\"expected\":true},{\"inputs\":[[],[1]],\"expected\":false}]}";
}
