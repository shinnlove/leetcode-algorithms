package com.shinnlove.springall.algorithm.leetcode.tree_05.paths;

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
 * LeetCode 111 · 二叉树的最小深度 / Minimum Depth of Binary Tree · Easy
 * 配套笔记  ../LT_0111_二叉树与多叉树_二叉树的最小深度.md
 * 最小深度不能把不存在的子树当作零高度候选。
 * 手算样例 1（参数列表 → 参考结果）  [[3,9,20,null,null,15,7]] → 2
 * 自测  先说清楚父节点能从一个子树获得哪些信息，再用只有一个孩子的节点检查空分支的贡献。
 * 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #414
 * https://leetcode.cn/problems/minimum-depth-of-binary-tree/
 * 递归、BFS、自顶向下 深度优先搜索
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0111.Minimum%20Depth%20of%20Binary%20Tree/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/111.%20Minimum%20Depth%20of%20Binary%20Tree
 */
public class LT0111MinimumDepthOfBinaryTree {
    /**
     * 解法 1 · 递归
     * 最小深度是根到最近叶子的节点数。注意「只有一侧孩子」的节点不是叶子，必须继续走向仅有的那一侧，否则会把缺失的孩子当成深度 $0$。 $n ≤ 10^5$。 递归时：空树为 $0$；缺左则 $1$ 加上右子树最小深度；缺右同理；两侧都在则取较小者加 $1$。 递归的终止条件是当前节点为空，此时返回 $0$；如果当前节点左右子树有一个为空，返回不为空的子树的最小深度加 $1$；如果当前节点左右子树都不为空，返回左右子树最小深度的较小值加 $1$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0111.Minimum%20Depth%20of%20Binary%20Tree/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minDepth(TreeNode root) {
                // 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return 0;
                }
                if (root.left == null) {
                    return 1 + minDepth(root.right);
                }
                if (root.right == null) {
                    return 1 + minDepth(root.left);
                }
                return 1 + Math.min(minDepth(root.left), minDepth(root.right));
            }
        }
    }

    /**
     * 解法 2 · BFS
     * 方法一可能先走完整棵深树才遇到最近叶子。最小深度对应最短路径，BFS 按层扩张，第一次到达叶子即可停止，偏斜树时常数更好。 使用队列实现广度优先搜索，初始时将根节点加入队列。每次从队列中取出一个节点，如果该节点是叶子节点，则直接返回当前深度；如果该节点不是叶子节点，则将该节点的所有非空子节点加入队列。继续搜索下一层节点，直到找到叶子节点。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0111.Minimum%20Depth%20of%20Binary%20Tree/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int minDepth(TreeNode root) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return 0;
                }
                Deque<TreeNode> q = new ArrayDeque<>();
                q.offer(root);
                int ans = 0;
                while (true) {
                    ++ans;
                    // 2. 先固定这一层的长度，新加入的节点留给下一轮，避免深度或时间多算一层。
                    for (int n = q.size(); n > 0; n--) {
                        TreeNode node = q.poll();
                        if (node.left == null && node.right == null) {
                            return ans;
                        }
                        if (node.left != null) {
                            q.offer(node.left);
                        }
                        if (node.right != null) {
                            q.offer(node.right);
                        }
                    }
                }
            }
        }
    }

    /**
     * 解法 3 · 自顶向下 深度优先搜索
     * 时间 O(n)，空间 O(h)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/111.%20Minimum%20Depth%20of%20Binary%20Tree
     */
    public static class Method3 {
        public static class Solution {
          public int minDepth(TreeNode root) {
            // 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if (root == null)
              return 0;

            Queue<TreeNode> q = new ArrayDeque<>(List.of(root));

            for (int step = 1; !q.isEmpty(); ++step)
              for (int sz = q.size(); sz > 0; --sz) {
                TreeNode node = q.poll();
                if (node.left == null && node.right == null)
                  return step;
                if (node.left != null)
                  q.offer(node.left);
                if (node.right != null)
                  q.offer(node.right);
              }

            throw new IllegalArgumentException();
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(111, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":111,\"name\":\"minDepth\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,9,20,null,null,15,7]],\"expected\":2},{\"inputs\":[[2,null,3,null,4,null,5,null,6]],\"expected\":5}]}";
}
