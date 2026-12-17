package com.shinnlove.springall.algorithm.leetcode.tree_05.construct;
import java.util.Deque;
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
 * LeetCode 1028 · 从先序遍历还原二叉树 / Recover a Tree From Preorder Traversal · Hard
 * 05_二叉树与多叉树 / 04_构造序列化与重建 · 全局 #765
 * https://leetcode.cn/problems/recover-a-tree-from-preorder-traversal/
 * 逐项迭代
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1028.%20Recover%20a%20Tree%20From%20Preorder%20Traversal
 */
public class LT1028RecoverATreeFromPreorderTraversal {
    /**
     * 解法 1 · 逐项维护状态
     * 完整实现位于本题的 Java 文件。返回处 `return new TreeNode(Integer.valueOf(traversal.substring(start, i)),` 给出了这一版最终取值的位置。
     * 时间 O(n)，空间 O(h)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1028.%20Recover%20a%20Tree%20From%20Preorder%20Traversal
     */
    public static class Method1 {
        public static class Solution {
          public TreeNode recoverFromPreorder(String traversal) {
            return recoverFromPreorder(traversal, 0);
          }

          private int i = 0;

          private TreeNode recoverFromPreorder(final String traversal, int depth) {
            int nDashes = 0;
            while (i + nDashes < traversal.length() && traversal.charAt(i + nDashes) == '-')
              ++nDashes;
            if (nDashes != depth)
              return null;

            i += depth;
            final int start = i;
            while (i < traversal.length() && Character.isDigit(traversal.charAt(i)))
              ++i;

            return new TreeNode(Integer.valueOf(traversal.substring(start, i)),
                                recoverFromPreorder(traversal, depth + 1),
                                recoverFromPreorder(traversal, depth + 1));
          }
        }
    }


    /**
     * 解法 2 · 双端队列、显式栈实现
     * 代码使用双端队列、显式栈。与首解相比，省去递归调用。 完整实现位于本题的 Java 文件。返回处 `return path.peek()` 给出了这一版最终取值的位置。
     * 逐节点栈解析为 O(n) 时间、O(n) 空间；若每次递归切分/搜索数组，偏斜输入可到 O(n²)。
     * 参考 https://github.com/liweiwei1419/LeetCode-Solutions-in-Good-Style/blob/acc8661338cc7c1ae067915fb16079a9e3e66847/08-1-Stack/%E8%A1%A5%E5%85%85/1028-recover-a-tree-from-preorder-traversal%EF%BC%88%E6%A0%88%E3%80%81%E9%9A%BE%E9%A2%98%EF%BC%89/src/Solution.java
     */
    public static class Method2 {
        public static class Solution {

            public TreeNode recoverFromPreorder(String S) {
                Deque<TreeNode> path = new LinkedList<>();
                int pos = 0;
                while (pos < S.length()) {
                    int level = 0;
                    while (S.charAt(pos) == '-') {
                        level++;
                        pos++;
                    }
                    int value = 0;
                    while (pos < S.length() && Character.isDigit(S.charAt(pos))) {
                        value = value * 10 + (S.charAt(pos) - '0');
                        pos++;
                    }
                    TreeNode node = new TreeNode(value);
                    if (level == path.size()) {
                        if (!path.isEmpty()) {
                            path.peek().left = node;
                        }
                    } else {
                        while (level != path.size()) {
                            path.pop();
                        }
                        path.peek().right = node;
                    }
                    path.push(node);
                }
                while (path.size() > 1) {
                    path.pop();
                }
                return path.peek();
            }
        }
    }


    /**
     * 解法 3 · 显式栈实现
     * 先按深度把序列拆成节点再递归挂左右孩子可以得到树， $n≤ 1000$ 可行，但要反复切分字符串。先序加上深度意味着：新节点的父结点是深度恰好比它小 $1$ 的最近节点，也就是当前栈中深度为 $d-1$ 的栈顶。 从左到右解析连续的 `-` 作为深度、数字作为权值；栈中节点深度等于其下标，新节点入栈前弹出所有深度不小于它的节点，再挂到新的栈顶左侧或右侧。 扫完后栈底即为根。实现里用栈大小表示深度，与序列中的短横线计数对齐。
     * 逐节点栈解析为 O(n) 时间、O(n) 空间；若每次递归切分/搜索数组，偏斜输入可到 O(n²)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1028.Recover%20a%20Tree%20From%20Preorder%20Traversal/README.md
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
            public TreeNode recoverFromPreorder(String traversal) {
                Stack<TreeNode> stack = new Stack<>();
                int i = 0;

                while (i < traversal.length()) {
                    int depth = 0;
                    while (i < traversal.length() && traversal.charAt(i) == '-') {
                        depth++;
                        i++;
                    }

                    int num = 0;
                    while (i < traversal.length() && Character.isDigit(traversal.charAt(i))) {
                        num = num * 10 + (traversal.charAt(i) - '0');
                        i++;
                    }

                    // Create the new node
                    TreeNode newNode = new TreeNode(num);

                    while (stack.size() > depth) {
                        stack.pop();
                    }
                    if (!stack.isEmpty()) {
                        if (stack.peek().left == null) {
                            stack.peek().left = newNode;
                        } else {
                            stack.peek().right = newNode;
                        }
                    }

                    stack.push(newNode);
                }
                return stack.isEmpty() ? null : stack.get(0);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1028, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1028,\"name\":\"recoverFromPreorder\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"1-2--3--4-5--6--7\"],\"expected\":[1,2,5,3,4,6,7]},{\"inputs\":[\"1-2--3---4-5--6---7\"],\"expected\":[1,2,5,3,null,6,null,4,null,7]},{\"inputs\":[\"1-401--349---90--88\"],\"expected\":[1,401,null,349,88,90]}]}";
}
