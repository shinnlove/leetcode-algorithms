package com.shinnlove.springall.algorithm.leetcode.tree_05.bst;
import java.util.ArrayList;
import java.util.Map;
import java.util.Iterator;
import java.util.TreeMap;
import java.util.List;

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
 * LeetCode 285 · 二叉搜索树中的中序后继 / Inorder Successor in BST · Medium
 * 配套笔记  ../LT_0285_二叉树与多叉树_二叉搜索树中的中序后继.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,1,3],1] → 2
 * 自测  仅比较父子值可能漏掉祖先的限制。检查左、右子树中更深的节点是否也满足对应的范围。
 * 05_二叉树与多叉树 / 05_二叉搜索树 · 全局 #1204
 * https://leetcode.cn/problems/inorder-successor-in-bst/
 * 二分搜索
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0285.Inorder%20Successor%20in%20BST/README.md
 */
public class LT0285InorderSuccessorInBst {
    /**
     * 解法 1 · 二分搜索
     * 中序后继是值大于 $p$ 的最小结点。BST 上可像二分一样走：当前值大于 $p$ 则它是候选并转向左，否则转向右。 走完整条路径后记下的候选即为后继，高度时间内完成。
     * 时间复杂度 O(h)，空间复杂度 O(1)。其中 h 为二叉搜索树的高度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0285.Inorder%20Successor%20in%20BST/README.md
     */
    public static class Method1 {
        /**
         * Definition for a binary tree node.
         * public class TreeNode {
         *     int val;
         *     TreeNode left;
         *     TreeNode right;
         *     TreeNode(int x) { val = x; }
         * }
         */
        public static class Solution {
            public TreeNode inorderSuccessor(TreeNode root, TreeNode p) {
                TreeNode ans = null;
                while (root != null) {
                    if (root.val > p.val) {
                        ans = root;
                        root = root.left;
                    } else {
                        root = root.right;
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 中序、递归
     * 按状态计：若实际展开 S 个调用、所有调用合计枚举 E 个转移，则时间 O(S+E+C)，C 为容器操作、复制及字符串处理的总成本；调用深度 D，活跃表项及缓冲 M，辅助 O(D+M)。该补充实现未单独核实仅用输入长度表示的紧界。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_285.java
     */
    public static class Method2 {
        public static class Solution {
        public TreeNode inorderSuccessor(TreeNode root, TreeNode p) {
            List<TreeNode> inorder = new ArrayList<>();
            dfs(root, inorder);
            for (int i = 0; i < inorder.size() - 1; i++) {
                if (inorder.get(i) == p) {
                    return inorder.get(i + 1);
                }
            }
            return null;
        }

        private List<TreeNode> dfs(TreeNode root, List<TreeNode> inorder) {
            // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if (root == null) {
                return inorder;
            }
            if (root.left != null) {
                // 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                dfs(root.left, inorder);
            }
            // 3. 样例 1 中，观察本行执行后 inorder 的变化（节选）  [树节点(1)] → [树节点(1),树节点(2)] → [树节点(1),树节点(2),树节点(3)]。
            inorder.add(root);
            if (root.right != null) {
                // 4. 跟踪右子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                dfs(root.right, inorder);
            }
            return inorder;
        }

        }
    }


    /**
     * 解法 3 · 递归调用实现
     * 时间 O(n)，空间 O(h)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/285.%20Inorder%20Successor%20in%20BST
     */
    public static class Method3 {
        public static class Solution {
          public TreeNode inorderSuccessor(TreeNode root, TreeNode p) {
            // 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if (root == null)
              return null;
            if (root.val <= p.val)
              return inorderSuccessor(root.right, p);

            TreeNode left = inorderSuccessor(root.left, p);
            return left == null ? root : left;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(285, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":285,\"name\":\"inorderSuccessor\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,1,3],1],\"expected\":2},{\"inputs\":[[5,3,6,2,4,null,null,1],6],\"expected\":null}]}";
}
