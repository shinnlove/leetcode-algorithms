package com.shinnlove.springall.algorithm.leetcode.tree_05.construct;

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
 * LeetCode 114 · 二叉树展开为链表 / Flatten Binary Tree to Linked List · Medium
 * 05_二叉树与多叉树 / 04_构造序列化与重建 · 全局 #143
 * https://leetcode.cn/problems/flatten-binary-tree-to-linked-list/
 * 寻找前驱节点、递归
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0114.Flatten%20Binary%20Tree%20to%20Linked%20List/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/114.%20Flatten%20Binary%20Tree%20to%20Linked%20List
 */
public class LT0114FlattenBinaryTreeToLinkedList {
    /**
     * 解法 1 · 寻找前驱节点
     * 先序展开可以用递归或栈先建出新链，但进阶要求 $O(1)$ 额外空间且原地修改。 $n ≤ 2000$。 先序中，左子树走完后的下一个节点就是原右子树的根。左子树最右节点恰是这段的前驱：把它的右指针接到原右子树，再把左子树整体接到当前右指针上并清空左指针。沿右链继续，无需递归栈。 先序遍历的访问顺序是“根、左子树、右子树”，左子树最后一个节点访问完后，接着会访问根节点的右子树节点。 因此，对于当前节点，如果其左子节点不为空，我们找到左子树的最右节点，作为前驱节点，然后将当前节点的右子节点赋给前驱节点的右子节点。然后将当前节点的左子节点赋给当前节点的右子节点，并将当前节点的左子节点置为空。然后将当前节点的右子节点作为下一个节点，继续处理，直至所有节点处理完毕。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是树中节点的个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0114.Flatten%20Binary%20Tree%20to%20Linked%20List/README.md
     */
    public static class Method1 {
        public static class Solution {
            public void flatten(TreeNode root) {
                // 先序展开可以用递归或栈先建出新链，但进阶要求 O(1) 额外空间且原地修改。 n \le 2000。 先序中，左子树走完后的下一个节点就是原右子树的根。左子树最右节点恰是这段的前驱：把它的右指针接到原右子树，再把左子树整体接到当前右指针上并清空左指针。沿右链继续，无需递归栈。
                while (root != null) {
                    if (root.left != null) {
                        TreeNode pre = root.left;
                        while (pre.right != null) {
                            pre = pre.right;
                        }

                        pre.right = root.right;

                        root.right = root.left;
                        root.left = null;
                    }
                    root = root.right;
                }
            }
        }
    }

    /**
     * 解法 2 · 递归
     * 完整实现位于本题的 Java 文件。返回处 `return` 给出了这一版最终取值的位置。
     * 时间 O(n)，空间 O(h)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/114.%20Flatten%20Binary%20Tree%20to%20Linked%20List
     */
    public static class Method2 {
        public static class Solution {
          public void flatten(TreeNode root) {
            if (root == null)
              return;

            Deque<TreeNode> stack = new ArrayDeque<>();
            stack.push(root);

            while (!stack.isEmpty()) {
              root = stack.pop();
              if (root.right != null)
                stack.push(root.right);
              if (root.left != null)
                stack.push(root.left);
              if (!stack.isEmpty())
                root.right = stack.peek();
              root.left = null;
            }
          }
        }
    }


    /**
     * 解法 3 · Morris-like
     * 代码使用递归调用。 完整实现位于本题的 Java 文件。返回处 `return` 给出了这一版最终取值的位置。
     * 时间 O(n)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/114.%20Flatten%20Binary%20Tree%20to%20Linked%20List
     */
    public static class Method3 {
        public static class Solution {
          public void flatten(TreeNode root) {
            if (root == null)
              return;

            flatten(root.left);
            flatten(root.right);

            TreeNode left = root.left;   // flattened left
            TreeNode right = root.right; // flattened right

            root.left = null;
            root.right = left;

            // Connect the original right subtree to the end of the new right subtree.
            TreeNode rightmost = root;
            while (rightmost.right != null)
              rightmost = rightmost.right;
            rightmost.right = right;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(114, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":114,\"name\":\"flatten\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,5,3,4,null,6]],\"expected\":[1,null,2,null,3,null,4,null,5,null,6]},{\"inputs\":[[]],\"expected\":[]},{\"inputs\":[[0]],\"expected\":[0]}]}";
}
