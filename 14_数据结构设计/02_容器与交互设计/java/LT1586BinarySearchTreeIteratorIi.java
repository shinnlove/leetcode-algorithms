package com.shinnlove.springall.algorithm.leetcode.design_14.containers;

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
 * LeetCode 1586 · 二叉搜索树迭代器 II / Binary Search Tree Iterator II · Medium
 * 配套笔记  ../LT_1586_数据结构设计_二叉搜索树迭代器_II.md
 * 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
 * 14_数据结构设计 / 02_容器与交互设计 · 全局 #1617
 * https://leetcode.cn/problems/binary-search-tree-iterator-ii/
 * 中序遍历 + 数组、显式栈中序遍历 + 数组、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1586.Binary%20Search%20Tree%20Iterator%20II/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1586.%20Binary%20Search%20Tree%20Iterator%20II
 */
public class LT1586BinarySearchTreeIteratorIi {
    /**
     * 解法 1 · 中序遍历 + 数组
     * 以 dfs(root) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 迭代器要同时支持 $next$ 与 $prev$，调用达 $10^5$ 次。只保存当前指针的栈式中序可以前进，回退却要重新找前驱。 中序遍历把 BST 展成有序数组，用下标 $i$ 表示当前位置。前进、后退都是 $i\pm 1$，判空即比较边界。初始化线性，之后每次操作常数时间。
     * 时间复杂度方面，初始化迭代器需要 O(n) 的时间，其中 n 是二叉搜索树的节点数。每次调用 next() 和 prev() 都需要 O(1) 的时间。空间复杂度方面，我们需要 O(n) 的空间存储二叉搜索树的所有节点的值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1586.Binary%20Search%20Tree%20Iterator%20II/README.md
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
        public static class BSTIterator {
            private List<Integer> nums = new ArrayList<>();
            private int i = -1;

            public BSTIterator(TreeNode root) {
                dfs(root);
            }

            public boolean hasNext() {
                return i < nums.size() - 1;
            }

            public int next() {
                return nums.get(++i);
            }

            public boolean hasPrev() {
                return i > 0;
            }

            public int prev() {
                return nums.get(--i);
            }

            private void dfs(TreeNode root) {
                if (root == null) {
                    return;
                }
                dfs(root.left);
                // 样例 1 中，观察本行执行后 nums 的变化（节选）  [3] → [3,7] → [3,7,9] → [3,7,9,15]。
                nums.add(root.val);
                dfs(root.right);
            }
        }

        /**
         * Your BSTIterator object will be instantiated and called as such:
         * BSTIterator obj = new BSTIterator(root);
         * boolean param_1 = obj.hasNext();
         * int param_2 = obj.next();
         * boolean param_3 = obj.hasPrev();
         * int param_4 = obj.prev();
         */
    }

    /**
     * 解法 2 · 显式栈中序遍历 + 数组
     * 迭代器要同时支持 $next$ 与 $prev$，调用达 $10^5$ 次。只保存当前指针的栈式中序可以前进，回退却要重新找前驱。先把整棵树展成有序数组，再用下标移动，在较短的树上是对的。 结点个数可达 $10^5$。左链使这次中序按结点个数递归，调用栈会溢出。 二叉搜索树的中序次序就是结点值的非降序。每个结点先走完左子树，再记下自己，再走右子树，不需要返回值。 因此用显式栈做中序遍历，把结点值写入 $nums$。指针 $i$ 初值为 $-1$。 $next$ 和 $prev$ 分别把 $i$ 加一或减一后返回 $nums[i]$，是否还能移动则比较 $i$ 与数组边界。
     * 时间复杂度方面，初始化迭代器需要 O(n) 的时间，其中 n 是二叉搜索树的节点数。每次调用 next() 和 prev() 都需要 O(1) 的时间。空间复杂度方面，我们需要 O(n) 的空间存储二叉搜索树的所有节点的值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1586.Binary%20Search%20Tree%20Iterator%20II/README.md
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
        public static class BSTIterator {
            private static class Frame {
                TreeNode node;
                int state;

                Frame(TreeNode node, int state) {
                    this.node = node;
                    this.state = state;
                }
            }

            private List<Integer> nums = new ArrayList<>();
            private int i = -1;

            public BSTIterator(TreeNode root) {
                if (root == null) {
                    return;
                }
                Deque<Frame> stk = new ArrayDeque<>();
                stk.push(new Frame(root, 0));
                while (!stk.isEmpty()) {
                    Frame cur = stk.pop();
                    // 样例 1 中，观察本行执行后 node 的变化（节选）  树节点(7) → 树节点(3) → 树节点(3) → 树节点(7)。
                    TreeNode node = cur.node;
                    if (cur.state == 0) {
                        stk.push(new Frame(node, 1));
                        if (node.left != null) {
                            stk.push(new Frame(node.left, 0));
                        }
                        continue;
                    }
                    nums.add(node.val);
                    if (node.right != null) {
                        stk.push(new Frame(node.right, 0));
                    }
                }
            }

            public boolean hasNext() {
                return i < nums.size() - 1;
            }

            public int next() {
                return nums.get(++i);
            }

            public boolean hasPrev() {
                return i > 0;
            }

            public int prev() {
                return nums.get(--i);
            }
        }

        /**
         * Your BSTIterator object will be instantiated and called as such:
         * BSTIterator obj = new BSTIterator(root);
         * boolean param_1 = obj.hasNext();
         * int param_2 = obj.next();
         * boolean param_3 = obj.hasPrev();
         * int param_4 = obj.prev();
         */
    }

    /**
     * 解法 3 · 位运算
     * 时间 Constructor: O(h) hasNext(): O(1) next(): O(h) hasPrev(): O(1) prev(): O(h)，空间 O(h)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1586.%20Binary%20Search%20Tree%20Iterator%20II
     */
    public static class Method3 {
        public static class BSTIterator {
          public BSTIterator(TreeNode root) {
            pushLeftsUntilNull(root);
          }

          public boolean hasNext() {
            return !nexts.isEmpty();
          }

          public int next() {
            Pair<TreeNode, Boolean> pair = nexts.pop();
            TreeNode root = pair.getKey();
            boolean fromNext = pair.getValue();
            if (fromNext)
              pushLeftsUntilNull(root.right);
            prevsAndCurr.push(root);
            return root.val;
          }

          public boolean hasPrev() {
            return prevsAndCurr.size() > 1;
          }

          public int prev() {
            nexts.push(new Pair<>(prevsAndCurr.pop(), /*fromNext=*/false));
            return prevsAndCurr.peek().val;
          }

          private void pushLeftsUntilNull(TreeNode root) {
            while (root != null) {
              nexts.push(new Pair<>(root, /*fromNext=*/true));
              // 样例 1 中，观察本行执行后 root 的变化（节选）  树节点(3) → null → 树节点(9) → null。
              root = root.left;
            }
          }

          private Deque<TreeNode> prevsAndCurr = new ArrayDeque<>();
          private Deque<Pair<TreeNode, /*fromNext=*/Boolean>> nexts = new ArrayDeque<>();
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1586, new Class<?>[]{Method1.BSTIterator.class, Method2.BSTIterator.class, Method3.BSTIterator.class}, CASES);
    }

    private static final String CASES = "{\"id\":1586,\"name\":\"BSTIterator\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"BSTIterator\",\"next\",\"next\",\"prev\",\"next\",\"hasNext\",\"next\",\"next\",\"next\",\"hasNext\",\"hasPrev\",\"prev\",\"prev\"],[[[7,3,15,null,null,9,20]],[],[],[],[],[],[],[],[],[],[],[],[]]],\"expected\":[null,3,7,3,7,true,9,15,20,false,true,15,9]}]}";
}
