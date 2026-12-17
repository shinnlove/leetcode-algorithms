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
 * LeetCode 222 · 完全二叉树的节点个数 / Count Complete Tree Nodes · Medium
 * 配套笔记  ../LT_0222_二叉树与多叉树_完全二叉树的节点个数.md
 * 利用完全二叉树特性跳过满子树。
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5,6]] → 6
 * 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #189
 * https://leetcode.cn/problems/count-complete-tree-nodes/
 * 递归、二分查找
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0222.Count%20Complete%20Tree%20Nodes/README.md
 */
public class LT0222CountCompleteTreeNodes {
    /**
     * 解法 1 · 递归
     * 完全二叉树仍可用普通递归统计左右子树规模。结点总数为 $1$ 加上两棵子树的结点数，遍历每个结点一次即可。 递归遍历整棵树，统计结点个数。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为树的结点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0222.Count%20Complete%20Tree%20Nodes/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int countNodes(TreeNode root) {
                // 完全二叉树仍可用普通递归统计左右子树规模。结点总数为 1 加上两棵子树的结点数，遍历每个结点一次即可。
                if (root == null) {
                    return 0;
                }
                return 1 + countNodes(root.left) + countNodes(root.right);
            }
        }
    }

    /**
     * 解法 2 · 二分查找
     * 方法一未利用“最后一层靠左填满”的结构，仍是线性扫描。左右子树高度相等则左子树为满二叉树，结点数可直接写成 $2^{left}$，只需递归右子树；否则右子树为满，递归左子树。 每次沿最左链求高为 $O(log n)$，递归层数亦为 $O(log n)$，总时间为 $O(log^2 n)$。 对于此题，我们还可以利用完全二叉树的特点，设计一个更快的算法。 完全二叉树的特点：叶子结点只能出现在最下层和次下层，且最下层的叶子结点集中在树的左部。需要注意的是，满二叉树肯定是完全二叉树，而完全二叉树不一定是满二叉树。 若满二叉树的层数为 $h$，则总结点数为 $2^h - 1$。 我们可以先对 $root$ 的左右子树进行高度统计，分别记为 $left$ 和 $right$。
     * 时间复杂度 O(log^2 n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0222.Count%20Complete%20Tree%20Nodes/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int countNodes(TreeNode root) {
                // 方法一未利用“最后一层靠左填满”的结构，仍是线性扫描。左右子树高度相等则左子树为满二叉树，结点数可直接写成 2^{left}，只需递归右子树；否则右子树为满，递归左子树。 每次沿最左链求高为 O(\log n)，递归层数亦为 O(\log n)，总时间为 O(\log^2 n)。
                if (root == null) {
                    return 0;
                }
                // 样例 1 中，观察本行执行后 left 的变化（节选）  2 → 1 → 0。
                int left = depth(root.left);
                int right = depth(root.right);
                if (left == right) {
                    return (1 << left) + countNodes(root.right);
                }
                return (1 << right) + countNodes(root.left);
            }

            private int depth(TreeNode root) {
                int d = 0;
                for (; root != null; root = root.left) {
                    ++d;
                }
                return d;
            }
        }
    }


    /**
     * 解法 3 · 二分定位实现
     * 完全树高度 h=O(log n)。逐节点遍历 O(n)，按左右高度跳过满子树可到 O(log² n)，栈最多 O(h)。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_222.java
     */
    public static class Method3 {
        public static class Solution {
        /*
         * credit: https://leetcode.com/problems/count-complete-tree-nodes/solution/
         */
        public int countNodes(TreeNode root) {
            // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if (root == null) {
                return 0;
            }
            int depth = getDepth(root);
            if (depth == 0) {
                return 1;
            }
            int left = 0;
            int right = (int) Math.pow(2, depth) - 1;
            // here the condition needs to be not bigger than right, instead of the typical strictly
            // smaller than right.
            while (left <= right) {
                int mid = left + (right - left) / 2;
                // this is to suppose the elements on the last level are numbered from 1 to
                // Math.pow(2, d) - 1, we are using
                // binary search here to find the right-most number
                if (exists(root, mid, depth)) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
            // number of all nodes equals all nodes in the previous level + all the nodes on the
            // last level indicated by variable "left"
            return (int) Math.pow(2, depth) - 1 + left;
        }

        private boolean exists(TreeNode root, int target, int depth) {
            /*An example complete tree in this algorithm:
             *         1
             *        /  \
             *       2    3
             *      / \  /
             *     1  2  3     (we use 1, 2, 3 at this level to indicate how this program runs instead of 4, 5, 6)
             *
             *     first, target is 1, we found 1 <= 1 (root), so we go to root.left, after going down to the last level (depth),
             *     we found this target exists: node != null, we return true from this function
             * */
            int left = 0;
            int right = (int) Math.pow(2, depth) - 1;
            for (int i = 0; i < depth; i++) {
                int mid = left + (right - left) / 2;
                if (target <= mid) {
                    root = root.left;
                    right = mid;
                } else {
                    root = root.right;
                    left = mid + 1;
                }
            }
            return root != null;
        }

        private int getDepth(TreeNode root) {
            int depth = 0;
            while (root.left != null) {
                // 2. 样例 1 中，观察本行执行后 root 的变化（节选）  树节点(2) → 树节点(4)。
                root = root.left;
                depth++;
            }
            return depth;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(222, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":222,\"name\":\"countNodes\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,4,5,6]],\"expected\":6},{\"inputs\":[[]],\"expected\":0},{\"inputs\":[[1]],\"expected\":1}]}";
}
