package com.shinnlove.springall.algorithm.leetcode.tree_05.traversal;
import java.util.Queue;
import java.util.LinkedList;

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
 * LeetCode 1315 · 祖父节点值为偶数的节点和 / Sum of Nodes with Even-Valued Grandparent · Medium
 * 配套笔记  ../LT_1315_二叉树与多叉树_祖父节点值为偶数的节点和.md
 * 手算样例 1（参数列表 → 参考结果）  [[6,7,8,2,7,1,3,9,null,1,4,null,null,null,5]] → 18
 * 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1149
 * https://leetcode.cn/problems/sum-of-nodes-with-even-valued-grandparent/
 * DFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1315.Sum%20of%20Nodes%20with%20Even-Valued%20Grandparent/README.md
 */
public class LT1315SumOfNodesWithEvenValuedGrandparent {
    /**
     * 解法 1 · DFS
     * 累加「祖父为偶数」的节点值。自底向上再回头找祖父，需要额外存父指针。自顶向下传递父节点的值：当前节点的父值为偶数时，其两个孩子恰为祖父为偶数的节点，直接加到答案里，再把自身值传给子树。根没有祖父，传入奇数占位即可。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为节点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1315.Sum%20of%20Nodes%20with%20Even-Valued%20Grandparent/README.md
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
            public int sumEvenGrandparent(TreeNode root) {
                return dfs(root, 1);
            }

            private int dfs(TreeNode root, int x) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return 0;
                }
                // 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                int ans = dfs(root.left, root.val) + dfs(root.right, root.val);
                if (x % 2 == 0) {
                    if (root.left != null) {
                        // 3. 本轮对 ans 的贡献是 root.left.val。手推时保留累加前后的两个值，检查是否多算了一次。
                        ans += root.left.val;
                    }
                    if (root.right != null) {
                        // 4. 样例 1 中，观察本行执行后 ans 的变化（节选）  9 → 5 → 9。
                        ans += root.right.val;
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 队列
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/liweiwei1419/LeetCode-Solutions-in-Good-Style/blob/acc8661338cc7c1ae067915fb16079a9e3e66847/08-2-Queue/1-Basic/1315-sum-of-nodes-with-even-valued-grandparent/src/Solution.java
     */
    public static class Method2 {
        public static class Solution {

            // 层序遍历

            // 如果是偶数，给它的孩子结点一个标记
            // 收到标记的，孩子节点入队的时候，加上孩子节点的值

            public int sumEvenGrandparent(TreeNode root) {
                Queue<TreeNode> queue = new LinkedList<>();
                queue.add(root);
                int res = 0;
                while (!queue.isEmpty()) {
                    TreeNode top = queue.poll();
                    boolean flag = false;
                    if ((top.val & 1) == 0) {
                        // 表示它的孩子节点开始收集工作
                        flag = true;
                    }

                    if (top.left != null) {
                        if (top.val < 0) {
                            // 1. 本轮对 res 的贡献是 top.left.val。手推时保留累加前后的两个值，检查是否多算了一次。
                            res += top.left.val;
                        }
                        if (flag) {
                            top.left.val *= -1;
                        }
                        queue.add(top.left);
                    }

                    if (top.right != null) {
                        if (top.val < 0) {
                            // 2. 本轮对 res 的贡献是 top.right.val。手推时保留累加前后的两个值，检查是否多算了一次。
                            res += top.right.val;
                        }

                        if (flag) {
                            top.right.val *= -1;
                        }
                        queue.add(top.right);
                    }
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1315, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1315,\"name\":\"sumEvenGrandparent\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[6,7,8,2,7,1,3,9,null,1,4,null,null,null,5]],\"expected\":18}]}";
}
