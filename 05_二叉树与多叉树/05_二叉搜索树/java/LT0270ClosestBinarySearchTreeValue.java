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
 * LeetCode 270 · 最接近的二叉搜索树值 / Closest Binary Search Tree Value · Easy
 * 配套笔记  ../LT_0270_二叉树与多叉树_最接近的二叉搜索树值.md
 * 手算样例 1（参数列表 → 参考结果）  [[4,2,5,1,3],3.714286] → 4
 * 自测  仅比较父子值可能漏掉祖先的限制。检查左、右子树中更深的节点是否也满足对应的范围。
 * 05_二叉树与多叉树 / 05_二叉搜索树 · 全局 #903
 * https://leetcode.cn/problems/closest-binary-search-tree-value/
 * 递归、迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0270.Closest%20Binary%20Search%20Tree%20Value/README.md
 */
public class LT0270ClosestBinarySearchTreeValue {
    /**
     * 解法 1 · 递归
     * 不必遍历整棵 BST：与 $target$ 比较后只走一侧。沿路更新与 $target$ 更近（并列取较小）的答案。 递归沿左或右下行即可。 我们定义一个递归函数 $dfs(node)$，表示从当前节点 $node$ 开始，寻找最接近目标值 $target$ 的节点。我们可以通过比较当前节点的值与目标值的差的绝对值，来更新答案，如果目标值小于当前节点的值，我们就递归地搜索左子树，否则我们递归地搜索右子树。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉搜索树的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0270.Closest%20Binary%20Search%20Tree%20Value/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int ans;
            private double target;
            private double diff = Double.MAX_VALUE;

            public int closestValue(TreeNode root, double target) {
                this.target = target;
                dfs(root);
                return ans;
            }

            private void dfs(TreeNode node) {
                // 1. 处理 node 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (node == null) {
                    return;
                }
                // 2. 样例 1 中，观察本行执行后 nxt 的变化（节选）  0.285714 → 1.714286 → 0.714286。
                double nxt = Math.abs(node.val - target);
                if (nxt < diff || (nxt == diff && node.val < ans)) {
                    diff = nxt;
                    ans = node.val;
                }
                node = target < node.val ? node.left : node.right;
                dfs(node);
            }
        }
    }

    /**
     * 解法 2 · 迭代
     * 同一路径可用迭代实现，去掉递归栈，空间降为常数。 我们可以将递归函数改写为迭代的形式，使用一个循环来模拟递归的过程。我们从根节点开始，判断当前节点的值与目标值的差的绝对值是否小于当前的最小差，如果是，我们就更新答案。然后根据目标值与当前节点的值的大小关系，决定向左子树还是右子树移动。当我们遍历到空节点时，循环结束。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是二叉搜索树的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0270.Closest%20Binary%20Search%20Tree%20Value/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int closestValue(TreeNode root, double target) {
                int ans = root.val;
                double diff = Double.MAX_VALUE;
                while (root != null) {
                    // 样例 1 中，观察本行执行后 nxt 的变化（节选）  0.285714 → 1.714286 → 0.714286。
                    double nxt = Math.abs(root.val - target);
                    if (nxt < diff || (nxt == diff && root.val < ans)) {
                        diff = nxt;
                        ans = root.val;
                    }
                    root = target < root.val ? root.left : root.right;
                }
                return ans;
            }
        }
    }


    /**
     * 解法 3 · 迭代 Inorder, O(k) time
     * Since inorder traversal gives sorted values, we can stop early once we find the first value greater than or equal to the target. At that point, the answer is either the current value or the previous value we visited (the predecessor). This avoids traversing the entire tree when the target is small.
     * 时间: O(k) in the average case and O(H+k) in the worst case, 空间: O(H)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/closest-binary-search-tree-value.md
     */
    public static class Method3 {
        public static class Solution {
            public int closestValue(TreeNode root, double target) {
                LinkedList<TreeNode> stack = new LinkedList();
                long pred = Long.MIN_VALUE;

                while (!stack.isEmpty() || root != null) {
                    while (root != null) {
                        // 样例 1 中，观察本行执行后 stack 的变化（节选）  [树节点(4)] → [树节点(4),树节点(2)] → [树节点(4),树节点(2),树节点(1)] → [树节点(4),树节点(3)]。
                        stack.add(root);
                        root = root.left;
                    }
                    root = stack.removeLast();

                    if (pred <= target && target < root.val)
                        return Math.abs(pred - target) <= Math.abs(root.val - target) ? (int) pred : root.val;

                    pred = root.val;
                    root = root.right;
                }
                return (int) pred;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(270, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":270,\"name\":\"closestValue\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[4,2,5,1,3],3.714286],\"expected\":4},{\"inputs\":[[1],4.428571],\"expected\":1}]}";
}
