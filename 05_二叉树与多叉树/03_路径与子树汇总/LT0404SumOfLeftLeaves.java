package com.shinnlove.springall.algorithm.leetcode.tree_05.paths;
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
 * LeetCode 404 · 左叶子之和 / Sum of Left Leaves · Easy
 * 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #586
 * https://leetcode.cn/problems/sum-of-left-leaves/
 * 递归、栈
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0404.Sum%20of%20Left%20Leaves/README.md
 */
public class LT0404SumOfLeftLeaves {
    /**
     * 解法 1 · 递归
     * 需要把「左孩子且为叶子」与普通左子树分开。若对每个节点都再扫一遍子树，会重复访问。 一次递归即可：右子树一律下探；左孩子若无子女则累加其值，否则继续递归。空树返回 $0$。判定叶子用左右指针同为空，避免额外遍历。 我们首先判断 `root` 是否为空，如果为空则返回 $0$。 否则，我们递归调用 `sumOfLeftLeaves` 函数计算 `root` 的右子树中所有左叶子之和，并将结果赋给答案变量 $ans$。然后我们判断 `root` 的左子节点是否存在，如果存在，我们判断其是否为叶子节点，如果是叶子节点，则将其值加到答案变量 $ans$ 中，否则我们递归调用 `sumOfLeftLeaves` 函数计算 `root` 的左子树中所有左叶子之和，并将结果加到答案变量 $ans$ 中。 最后返回答案即可。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉树的节点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0404.Sum%20of%20Left%20Leaves/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int sumOfLeftLeaves(TreeNode root) {
                if (root == null) {
                    return 0;
                }
                int ans = sumOfLeftLeaves(root.right);
                if (root.left != null) {
                    if (root.left.left == root.left.right) {
                        ans += root.left.val;
                    } else {
                        ans += sumOfLeftLeaves(root.left);
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 栈
     * 方法一的判定规则不变，只是把递归改成显式栈：弹出节点后，左叶子直接累加，否则将左孩子入栈；右孩子存在则入栈。 渐近复杂度相同，实现上去掉递归深度限制。 我们也可以将方法一的递归改为迭代，使用栈来模拟递归的过程。 与方法一类似，我们首先判断 `root` 是否为空，如果为空则返回 $0$。 否则，我们初始化答案变量 $ans$ 为 $0$，然后初始化栈 $stk$，将 `root` 加入栈中。 当栈不为空时，我们弹出栈顶元素 `root`，如果 `root` 的左子节点存在，我们判断其是否为叶子节点，如果是叶子节点，则将其值加到答案变量 $ans$ 中，否则我们将其左子节点加入栈中。然后我们判断 `root` 的右子节点是否存在，如果存在，我们将其加入栈中。 最后返回答案即可。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉树的节点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0404.Sum%20of%20Left%20Leaves/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int sumOfLeftLeaves(TreeNode root) {
                if (root == null) {
                    return 0;
                }
                Deque<TreeNode> stk = new ArrayDeque<>();
                stk.push(root);
                int ans = 0;
                while (!stk.isEmpty()) {
                    root = stk.pop();
                    if (root.left != null) {
                        if (root.left.left == root.left.right) {
                            ans += root.left.val;
                        } else {
                            stk.push(root.left);
                        }
                    }
                    if (root.right != null) {
                        stk.push(root.right);
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 3 · 队列
     * 用队列保存当前待处理的节点或状态，出队后再扩展下一批。
     * 树有 n 个节点。遍历、建父映射或逐层处理的时间 O(n)，显式存储或递归栈保守上界 O(n)；只沿祖先链维护状态时为 O(h)。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_404.java
     */
    public static class Method3 {
        public static class Solution {
        /*
         * My completely original solution on 11/4/2021.
         */
        public int sumOfLeftLeaves(TreeNode root) {
            Queue<TreeNode> queue = new LinkedList<>();
            queue.offer(root);
            int level = 0;
            int sum = 0;
            while (!queue.isEmpty()) {
                int size = queue.size();
                for (int i = 0; i < size; i++) {
                    // 从队首取出待扩展状态；新发现的状态从队尾加入。
                    TreeNode curr = queue.poll();
                    if (curr == null) {
                        continue;
                    }
                    if (level > 0 && curr.left == null && curr.right == null && i % 2 != 1) {
                        sum += curr.val;
                    }
                    queue.offer(curr.left);
                    queue.offer(curr.right);
                }
                level++;
            }
            return sum;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(404, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":404,\"name\":\"sumOfLeftLeaves\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,9,20,null,null,15,7]],\"expected\":24},{\"inputs\":[[1]],\"expected\":0}]}";
}
