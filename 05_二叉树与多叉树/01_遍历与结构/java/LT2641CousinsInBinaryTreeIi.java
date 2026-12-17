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
 * LeetCode 2641 · 二叉树的堂兄弟节点 II / Cousins in Binary Tree II · Medium
 * 配套笔记  ../LT_2641_二叉树与多叉树_二叉树的堂兄弟节点_II.md
 * 手算样例 1（参数列表 → 参考结果）  [[5,4,9,1,10,null,7]] → [0,0,0,7,7,null,11]
 * 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1166
 * https://leetcode.cn/problems/cousins-in-binary-tree-ii/
 * 两次 DFS、BFS、状态遍历
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2641.Cousins%20in%20Binary%20Tree%20II/README.md
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/102/c/README.md
 */
public class LT2641CousinsInBinaryTreeIi {
    /**
     * 解法 1 · 两次 DFS
     * 每个节点要改成「同层节点值和减去自己与兄弟的和」。若对每个节点再扫一层， $n ≤ 10^5$ 会重复求和。同层总和只依赖深度，可先一次性求出。 第一次 DFS 累加各层和 $s[depth]$；第二次在父节点处用子层总和减去两兄弟的值写回。根没有堂兄弟，置 $0$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2641.Cousins%20in%20Binary%20Tree%20II/README.md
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
            private List<Integer> s = new ArrayList<>();

            public TreeNode replaceValueInTree(TreeNode root) {
                dfs1(root, 0);
                root.val = 0;
                dfs2(root, 0);
                return root;
            }

            private void dfs1(TreeNode root, int depth) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return;
                }
                if (s.size() <= depth) {
                    // 2. 样例 1 中，观察本行执行后 s 的变化（节选）  [0] → [5,0] → [5,4,0]。
                    s.add(0);
                }
                s.set(depth, s.get(depth) + root.val);
                dfs1(root.left, depth + 1);
                dfs1(root.right, depth + 1);
            }

            private void dfs2(TreeNode root, int depth) {
                int l = root.left == null ? 0 : root.left.val;
                int r = root.right == null ? 0 : root.right.val;
                int sub = l + r;
                ++depth;
                if (root.left != null) {
                    root.left.val = s.get(depth) - sub;
                    dfs2(root.left, depth);
                }
                if (root.right != null) {
                    root.right.val = s.get(depth) - sub;
                    dfs2(root.right, depth);
                }
            }
        }
    }

    /**
     * 解法 2 · BFS
     * 方法一用两次递归并保存全部层和。按层 BFS 时，当前层已在队列中，可先累加下一层节点值，再按父节点扣掉兄弟和写回，省去显式层和数组与第二遍 DFS。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2641.Cousins%20in%20Binary%20Tree%20II/README.md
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
        public static class Solution {
            public TreeNode replaceValueInTree(TreeNode root) {
                root.val = 0;
                List<TreeNode> q = List.of(root);
                while (!q.isEmpty()) {
                    List<TreeNode> t = new ArrayList<>();
                    int s = 0;
                    for (TreeNode node : q) {
                        if (node.left != null) {
                            t.add(node.left);
                            // 1. 本轮对 s 的贡献是 node.left.val。手推时保留累加前后的两个值，检查是否多算了一次。
                            s += node.left.val;
                        }
                        if (node.right != null) {
                            t.add(node.right);
                            // 2. 本轮对 s 的贡献是 node.right.val。手推时保留累加前后的两个值，检查是否多算了一次。
                            s += node.right.val;
                        }
                    }
                    for (TreeNode node : q) {
                        int sub = (node.left == null ? 0 : node.left.val)
                            + (node.right == null ? 0 : node.right.val);
                        if (node.left != null) {
                            node.left.val = s - sub;
                        }
                        if (node.right != null) {
                            node.right.val = s - sub;
                        }
                    }
                    // 3. 样例 1 中，观察本行执行后 q 的变化（节选）  [树节点(0),树节点(0)] → [树节点(7),树节点(7),树节点(11)] → []。
                    q = t;
                }
                return root;
            }
        }
    }

    /**
     * 解法 3 · 逐项维护状态
     * 下面代码用双数组实现 BFS，原理请看【基础算法精讲 13】。 请看【双周赛 102】 第三题。 下文将具有相同父节点的节点互称为兄弟节点。 对于一个节点 $x$ 来说，它的所有堂兄弟节点值的和，等于 $x$ 这一层的所有节点值之和减去 $x$ 及其兄弟节点的值之和。 比如示例 1： - $4$ 的左右儿子的节点值，都被更新成了 $7$，也就是左右儿子这一层的节点值之和 $1+10+7=18$，减去 $4$ 的左右儿子的节点值之和 $1+10=11$，得到 $7$。 - $9$ 的右儿子的节点值，被更新成了 $11$，也就是右儿子这一层的节点值之和 $1+10+7=18$，减去 $9$ 的右儿子的节点值 $7$，得到 $11$。 怎么实现呢？ 用 BFS 遍历二叉树，对于每一层： - 首先，遍历当前层的每个节点，通过节点的左右儿子，计算下一层的节点值之和 $nextLevelSum$。
     * 时间复杂度：O(n)，其中 n 为二叉树的节点个数。 空间复杂度：O(n)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/102/c/README.md
     */
    public static class Method3 {
        public static class Solution {
            public TreeNode replaceValueInTree(TreeNode root) {
                root.val = 0;
                List<TreeNode> q = List.of(root);
                while (!q.isEmpty()) {
                    List<TreeNode> tmp = q;
                    q = new ArrayList<>();

                    // 计算下一层的节点值之和
                    int nextLevelSum = 0;
                    for (TreeNode node : tmp) {
                        if (node.left != null) {
                            // 样例 1 中，观察本行执行后 q 的变化（节选）  [树节点(4)] → [树节点(1)]。
                            q.add(node.left);
                            nextLevelSum += node.left.val;
                        }
                        if (node.right != null) {
                            q.add(node.right);
                            nextLevelSum += node.right.val;
                        }
                    }

                    // 再次遍历，更新下一层的节点值
                    for (TreeNode node : tmp) {
                        int childrenSum = (node.left != null ? node.left.val : 0) +
                                          (node.right != null ? node.right.val : 0);
                        if (node.left != null) node.left.val = nextLevelSum - childrenSum;
                        if (node.right != null) node.right.val = nextLevelSum - childrenSum;
                    }
                }
                return root;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2641, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2641,\"name\":\"replaceValueInTree\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[5,4,9,1,10,null,7]],\"expected\":[0,0,0,7,7,null,11]},{\"inputs\":[[3,1,2]],\"expected\":[0,0,0]}]}";
}
