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
 * LeetCode 106 · 从中序与后序遍历序列构造二叉树 / Construct Binary Tree from Inorder and Postorder Traversal · Medium
 * 配套笔记  ../LT_0106_二叉树与多叉树_从中序与后序遍历序列构造二叉树.md
 * 后序末尾定根，仍用中序划分。
 * 手算样例 1（参数列表 → 参考结果）  [[9,3,15,20,7],[9,15,7,20,3]] → [3,9,20,null,null,15,7]
 * 自测  用只有右孩子的树试推。缺失的左孩子和已经读完输入是两种不同情况。
 * 05_二叉树与多叉树 / 04_构造序列化与重建 · 全局 #212
 * https://leetcode.cn/problems/construct-binary-tree-from-inorder-and-postorder-traversal/
 * 哈希表 + 递归、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0106.Construct%20Binary%20Tree%20from%20Inorder%20and%20Postorder%20Traversal/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/106.%20Construct%20Binary%20Tree%20from%20Inorder%20and%20Postorder%20Traversal
 */
public class LT0106ConstructBinaryTreeFromInorderAndPostorderTraversal {
    /**
     * 解法 1 · 哈希表 + 递归
     * 以 dfs(0, 0, n) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 后序的最后一个元素是根，中序同样给出左右子树的分界。每次线性查找根的位置仍可能 $O(n^2)$。值互不相同，因此先把中序下标放入哈希表。当前后序区间的末元素为根，中序中该值左侧长度即左子树规模，据此切分两段后序并递归。 后序遍历的最后一个节点是根节点，我们可以根据这个特点找到根节点在中序遍历中的位置，然后递归地构造左右子树。 具体地，我们先用一个哈希表 $d$ 存储中序遍历中每个节点的位置。然后我们设计一个递归函数 $dfs(i, j, n)$，其中 $i$ 和 $j$ 分别表示中序遍历和后序遍历的起点，而 $n$ 表示子树包含的节点数。函数的逻辑如下： - 如果 $n ≤ 0$，说明子树为空，返回空节点。 - 否则，取出后序遍历的最后一个节点 $v$，然后我们在哈希表 $d$ 中找到 $v$ 在中序遍历中的位置，设为 $k$。那么左子树包含的节点数为 $k - i$，右子树包含的节点数为 $n - k + i - 1$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0106.Construct%20Binary%20Tree%20from%20Inorder%20and%20Postorder%20Traversal/README.md
     */
    public static class Method1 {
        public static class Solution {
            private Map<Integer, Integer> d = new HashMap<>();
            private int[] postorder;

            public TreeNode buildTree(int[] inorder, int[] postorder) {
                // 后序的最后一个元素是根，中序同样给出左右子树的分界。每次线性查找根的位置仍可能 O(n^2)。值互不相同，因此先把中序下标放入哈希表。当前后序区间的末元素为根，中序中该值左侧长度即左子树规模，据此切分两段后序并递归。
                this.postorder = postorder;
                int n = inorder.length;
                for (int i = 0; i < n; ++i) {
                    // 样例 1 中，观察本行执行后 d 的变化（节选）  {9:0} → {3:1,9:0} → {3:1,9:0,15:2} → {3:1,20:3,9:0,15:2}。
                    d.put(inorder[i], i);
                }
                return dfs(0, 0, n);
            }

            private TreeNode dfs(int i, int j, int n) {
                if (n <= 0) {
                    return null;
                }
                int v = postorder[j + n - 1];
                int k = d.get(v);
                TreeNode l = dfs(i, j, k - i);
                TreeNode r = dfs(k + 1, j + k - i, n - k + i - 1);
                return new TreeNode(v, l, r);
            }
        }
    }

    /**
     * 解法 2 · 哈希计数
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/106.%20Construct%20Binary%20Tree%20from%20Inorder%20and%20Postorder%20Traversal
     */
    public static class Method2 {
        public static class Solution {
          public TreeNode buildTree(int[] inorder, int[] postorder) {
            Map<Integer, Integer> inToIndex = new HashMap<>();

            for (int i = 0; i < inorder.length; ++i)
              inToIndex.put(inorder[i], i);

            return build(inorder, 0, inorder.length - 1, postorder, 0, postorder.length - 1, inToIndex);
          }

          TreeNode build(int[] inorder, int inStart, int inEnd, int[] postorder, int postStart, int postEnd,
                         Map<Integer, Integer> inToIndex) {
            // 1. 边界自测  令 inStart 恰好等于 inEnd，不会进入这一分支。若改变比较符号，最小反例是什么？
            if (inStart > inEnd)
              return null;

            final int rootVal = postorder[postEnd];
            final int rootInIndex = inToIndex.get(rootVal);
            final int leftSize = rootInIndex - inStart;

            // 2. 样例 1 中，观察本行执行后 root 的变化（节选）  树节点(3) → 树节点(9) → 树节点(20) → 树节点(15)。
            TreeNode root = new TreeNode(rootVal);
            root.left = build(inorder, inStart, rootInIndex - 1, postorder, postStart,
                              postStart + leftSize - 1, inToIndex);
            root.right = build(inorder, rootInIndex + 1, inEnd, postorder, postStart + leftSize,
                               postEnd - 1, inToIndex);
            return root;
          }
        }
    }


    /**
     * 解法 3 · 深度优先搜索
     * The last element of postorder is always the root. Once we identify the root, we find it in the inorder array. Everything to the left of the root in inorder belongs to the left subtree, and everything to the right belongs to the right subtree. We recursively apply this logic, slicing the arrays accordingly.
     * 时间: O(n ^ 2) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/construct-binary-tree-from-inorder-and-postorder-traversal.md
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
            public TreeNode buildTree(int[] inorder, int[] postorder) {
                if (postorder.length == 0 || inorder.length == 0) {
                    return null;
                }

                // 样例 1 中，观察本行执行后 root 的变化（节选）  树节点(3) → 树节点(9) → 树节点(20) → 树节点(15)。
                TreeNode root = new TreeNode(postorder[postorder.length - 1]);
                int mid = 0;
                for (int i = 0; i < inorder.length; i++) {
                    if (inorder[i] == postorder[postorder.length - 1]) {
                        mid = i;
                        break;
                    }
                }

                root.left = buildTree(
                    Arrays.copyOfRange(inorder, 0, mid),
                    Arrays.copyOfRange(postorder, 0, mid)
                );
                root.right = buildTree(
                    Arrays.copyOfRange(inorder, mid + 1, inorder.length),
                    Arrays.copyOfRange(postorder, mid, postorder.length - 1)
                );

                return root;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(106, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":106,\"name\":\"buildTree\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[9,3,15,20,7],[9,15,7,20,3]],\"expected\":[3,9,20,null,null,15,7]},{\"inputs\":[[-1],[-1]],\"expected\":[-1]}]}";
}
