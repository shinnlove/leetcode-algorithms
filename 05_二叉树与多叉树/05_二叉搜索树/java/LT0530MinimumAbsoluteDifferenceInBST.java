package com.shinnlove.springall.algorithm.leetcode.tree_05.bst;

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
 * LeetCode 530 · 二叉搜索树的最小绝对差 / Minimum Absolute Difference in BST · Easy
 * 配套笔记  ../LT_0530_二叉树与多叉树_二叉搜索树的最小绝对差.md
 * 最小差只需比较中序相邻值。
 * 手算样例 1（参数列表 → 参考结果）  [[4,2,6,1,3]] → 1
 * 自测  仅比较父子值可能漏掉祖先的限制。检查左、右子树中更深的节点是否也满足对应的范围。
 * 05_二叉树与多叉树 / 05_二叉搜索树 · 全局 #249
 * https://leetcode.cn/problems/minimum-absolute-difference-in-bst/
 * 中序遍历、显式栈中序遍历
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0530.Minimum%20Absolute%20Difference%20in%20BST/README.md
 */
public class LT0530MinimumAbsoluteDifferenceInBST {
    /**
     * 解法 1 · 中序遍历
     * 任意两点差的最小值，在无序树上要比较所有点对。BST 的中序是递增序列，最小差只可能出现在相邻两项之间。 中序遍历时维护前驱，用当前值减前驱更新答案。前驱初值取负无穷，避免第一个节点参与减法。一次中序即可。 题目需要我们求任意两个节点值之间的最小差值，而二叉搜索树的中序遍历是一个递增序列，因此我们只需要求中序遍历中相邻两个节点值之间的最小差值即可。 我们可以使用递归的方法来实现中序遍历，过程中用一个变量 $pre$ 来保存前一个节点的值，这样我们就可以在遍历的过程中求出相邻两个节点值之间的最小差值。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉搜索树的节点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0530.Minimum%20Absolute%20Difference%20in%20BST/README.md
     */
    public static class Method1 {
        public static class Solution {
            private final int inf = 1 << 30;
            // 1. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
            private int ans = inf;
            private int pre = -inf;

            public int getMinimumDifference(TreeNode root) {
                dfs(root);
                return ans;
            }

            private void dfs(TreeNode root) {
                // 2. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return;
                }
                // 3. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                dfs(root.left);
                ans = Math.min(ans, root.val - pre);
                // 4. 样例 1 中，观察本行执行后 pre 的变化（节选）  1 → 2 → 3 → 4。
                pre = root.val;
                dfs(root.right);
            }
        }
    }

    /**
     * 解法 2 · 显式栈中序遍历
     * 任意两点差的最小值，在无序树上要比较所有点对。二叉搜索树的中序是递增序列，最小差只可能出现在相邻两项之间。先递归中序、用当前值减去前驱，在较短的树上是对的。 结点个数可达 $10^4$。左链使这次中序按结点个数递归，调用栈会溢出。 每个结点只需要前一个值，不需要子树的返回值，只要先走完左子树、再看自己、再走右子树。 因此用显式栈做中序遍历。进入结点时压入退出标记和左孩子；退出时用当前值减去前驱更新答案，再压入右孩子。前驱初值取负无穷，第一个结点不会成为答案。 题目要求任意两个结点值的最小差。二叉搜索树的中序遍历是递增序列，所以最小差只会出现在中序相邻的两个值之间。 我们用显式栈完成这次中序遍历，并用 $pre$ 保存前一个结点的值，初值为负无穷。进入结点时压入退出标记和左孩子；退出时用当前值减去 $pre$ 更新答案，然后把 $pre$ 改成当前值，再压入右孩子。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉搜索树的节点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0530.Minimum%20Absolute%20Difference%20in%20BST/README.md
     */
    public static class Method2 {
        public static class Solution {
            private static class Frame {
                TreeNode node;
                int state;

                Frame(TreeNode node, int state) {
                    this.node = node;
                    this.state = state;
                }
            }

            public int getMinimumDifference(TreeNode root) {
                final int inf = 1 << 30;
                // 1. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                int ans = inf;
                int pre = -inf;
                // 2. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return ans;
                }
                Deque<Frame> stk = new ArrayDeque<>();
                stk.push(new Frame(root, 0));
                while (!stk.isEmpty()) {
                    Frame cur = stk.pop();
                    // 3. 样例 1 中，观察本行执行后 node 的变化（节选）  树节点(4) → 树节点(2) → 树节点(1) → 树节点(1)。
                    TreeNode node = cur.node;
                    if (cur.state == 0) {
                        stk.push(new Frame(node, 1));
                        if (node.left != null) {
                            stk.push(new Frame(node.left, 0));
                        }
                        continue;
                    }
                    // 4. ans 是滚动维护的历史最小值。新候选 node.val - pre 不能改进时保留原值。
                    ans = Math.min(ans, node.val - pre);
                    pre = node.val;
                    if (node.right != null) {
                        stk.push(new Frame(node.right, 0));
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 3 · 逐项维护状态
     * 树有 n 个节点。遍历、建父映射或逐层处理的时间 O(n)，显式存储或递归栈保守上界 O(n)；只沿祖先链维护状态时为 O(h)。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0501_0600/s0530_minimum_absolute_difference_in_bst/Solution.java
     */
    public static class Method3 {
        /*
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
            // 1. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
            private int ans = Integer.MAX_VALUE;
            private int prev = Integer.MAX_VALUE;

            public int getMinimumDifference(TreeNode root) {
                // 2. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return ans;
                }
                getMinimumDifference(root.left);
                // 3. ans 是滚动维护的历史最小值。新候选 Math.abs(root.val - prev) 不能改进时保留原值。
                ans = Math.min(ans, Math.abs(root.val - prev));
                prev = root.val;
                getMinimumDifference(root.right);
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(530, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":530,\"name\":\"getMinimumDifference\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[4,2,6,1,3]],\"expected\":1},{\"inputs\":[[1,0,48,null,null,12,49]],\"expected\":1}]}";
}
