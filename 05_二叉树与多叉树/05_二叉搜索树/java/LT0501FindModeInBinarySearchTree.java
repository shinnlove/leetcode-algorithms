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
 * LeetCode 501 · 二叉搜索树中的众数 / Find Mode in Binary Search Tree · Easy
 * 配套笔记  ../LT_0501_二叉树与多叉树_二叉搜索树中的众数.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,null,2,2]] → [2]
 * 自测  仅比较父子值可能漏掉祖先的限制。检查左、右子树中更深的节点是否也满足对应的范围。
 * 05_二叉树与多叉树 / 05_二叉搜索树 · 全局 #582
 * https://leetcode.cn/problems/find-mode-in-binary-search-tree/
 * 题解实现、显式栈中序遍历、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0501.Find%20Mode%20in%20Binary%20Search%20Tree/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/501.%20Find%20Mode%20in%20Binary%20Search%20Tree
 */
public class LT0501FindModeInBinarySearchTree {
    /**
     * 解法 1 · 中序统计相同值的连续段
     * 众数即出现次数最多的值。若先遍历整棵树再哈希计数，时间和空间均为 $O(n)$，在 $n ≤ 10^4$ 时可以接受，但没有用到二叉搜索树的有序性。 中序遍历得到的是非降序列，相同值必然相邻。因此只需在中序过程中维护前驱、当前连续次数与历史最大次数：次数更大则重置答案，次数持平则追加。一遍中序即可在 $O(h)$ 额外空间内收集全部众数。
     * 中序统计连续值的出现段。时间 O(n)，递归栈 O(h)，另计返回答案。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0501.Find%20Mode%20in%20Binary%20Search%20Tree/README.md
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
            private int mx;
            private int cnt;
            private TreeNode prev;
            private List<Integer> res;

            public int[] findMode(TreeNode root) {
                res = new ArrayList<>();
                dfs(root);
                int[] ans = new int[res.size()];
                for (int i = 0; i < res.size(); ++i) {
                    ans[i] = res.get(i);
                }
                return ans;
            }

            private void dfs(TreeNode root) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return;
                }
                // 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                dfs(root.left);
                cnt = prev != null && prev.val == root.val ? cnt + 1 : 1;
                if (cnt > mx) {
                    // 3. 样例 1 中，观察本行执行后 res 的变化（节选）  [1] → [2]。
                    res = new ArrayList<>(Arrays.asList(root.val));
                    mx = cnt;
                } else if (cnt == mx) {
                    res.add(root.val);
                }
                prev = root;
                // 4. 跟踪右子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                dfs(root.right);
            }
        }
    }

    /**
     * 解法 2 · 显式栈中序遍历
     * 众数是出现次数最多的值。先遍历整棵树再哈希计数，在 $n ≤ 10^4$ 时时间够用，但没有用到二叉搜索树的有序性。 中序会先走进左孩子。一条长度为 $10^4$ 的链按结点个数递归，调用栈会溢出。 中序得到的是非降序列，相同值必然相邻。因此只需要前一个值、当前连续次数和历史最大次数，不必等子树返回。 用显式栈做中序遍历。进入结点时压入退出标记和左孩子；退出时按连续次数更新答案，再压入右孩子。次数更大就重置答案，次数持平就追加。 二叉搜索树的中序遍历是非降序列，相同的值必然相邻。我们用显式栈完成这次中序遍历，并维护前一个值、当前连续次数和历史最大次数。进入结点时压入退出标记和左孩子；退出时，若当前值与前一个值相同则连续次数加一，否则置为 $1$。连续次数超过历史最大次数时重置答案，相等时把当前值追加进答案，然后压入右孩子。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉搜索树的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0501.Find%20Mode%20in%20Binary%20Search%20Tree/README.md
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

            public int[] findMode(TreeNode root) {
                Integer prev = null;
                int mx = 0;
                int cnt = 0;
                List<Integer> res = new ArrayList<>();
                if (root != null) {
                    Deque<Frame> stk = new ArrayDeque<>();
                    stk.push(new Frame(root, 0));
                    while (!stk.isEmpty()) {
                        Frame cur = stk.pop();
                        // 1. 样例 1 中，观察本行执行后 node 的变化（节选）  树节点(1) → 树节点(1) → 树节点(2) → 树节点(2)。
                        TreeNode node = cur.node;
                        if (cur.state == 0) {
                            stk.push(new Frame(node, 1));
                            if (node.left != null) {
                                stk.push(new Frame(node.left, 0));
                            }
                            continue;
                        }
                        cnt = prev != null && prev == node.val ? cnt + 1 : 1;
                        // 2. 边界自测  令 cnt 恰好等于 mx，不会进入这一分支。若改变比较符号，最小反例是什么？
                        if (cnt > mx) {
                            res = new ArrayList<>(Arrays.asList(node.val));
                            mx = cnt;
                        } else if (cnt == mx) {
                            res.add(node.val);
                        }
                        prev = node.val;
                        if (node.right != null) {
                            stk.push(new Frame(node.right, 0));
                        }
                    }
                }
                int[] ans = new int[res.size()];
                for (int i = 0; i < res.size(); ++i) {
                    ans[i] = res.get(i);
                }
                return ans;
            }
        }
    }

    /**
     * 解法 3 · 逐项维护状态
     * 时间 O(n)，空间 O(log n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/501.%20Find%20Mode%20in%20Binary%20Search%20Tree
     */
    public static class Method3 {
        public static class Solution {
          public int[] findMode(TreeNode root) {
            List<Integer> ans = new ArrayList<>();
            // count[0] := currCount
            // count[1] := maxCount
            int[] count = new int[2];

            inorder(root, count, ans);
            return ans.stream().mapToInt(Integer::intValue).toArray();
          }

          private TreeNode pred = null;

          private void inorder(TreeNode root, int[] count, List<Integer> ans) {
            // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if (root == null)
              return;

            inorder(root.left, count, ans);
            updateCount(root, count, ans);
            inorder(root.right, count, ans);
          }

          private void updateCount(TreeNode root, int[] count, List<Integer> ans) {
            if (pred != null && pred.val == root.val)
              ++count[0];
            else
              count[0] = 1;

            if (count[0] > count[1]) {
              count[1] = count[0];
              ans.clear();
              // 2. 样例 1 中，观察本行执行后 ans 的变化（节选）  [1] → [2]。
              ans.add(root.val);
            } else if (count[0] == count[1]) {
              ans.add(root.val);
            }

            pred = root;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(501, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":501,\"name\":\"findMode\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,null,2,2]],\"expected\":[2]},{\"inputs\":[[0]],\"expected\":[0]}]}";
}
