package com.shinnlove.springall.algorithm.leetcode.tree_05.traversal;
import java.util.List;
import java.util.ArrayList;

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
 * LeetCode 1161 · 最大层内元素和 / Maximum Level Sum of a Binary Tree · Medium
 * 配套笔记  ../LT_1161_二叉树与多叉树_最大层内元素和.md
 * 每层求和，保留最早最大层。
 * 手算样例 1（参数列表 → 参考结果）  [[1,7,0,7,-8,null,null]] → 2
 * 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #234
 * https://leetcode.cn/problems/maximum-level-sum-of-a-binary-tree/
 * BFS、DFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1161.Maximum%20Level%20Sum%20of%20a%20Binary%20Tree/README.md
 */
public class LT1161MaximumLevelSumOfABinaryTree {
    /**
     * 解法 1 · BFS
     * 层号与层和天然对应层次遍历。BFS 按层取出当前队列中的全部结点并求和，同时记下更大层和对应的层号；和相等时不更新，从而保留较小层号。整棵树访问一次。 BFS 层次遍历，求每一层的节点和，找出节点和最大的层，若有多个层的节点和最大，则返回最小的层。 具体地，我们使用一个队列 $q$ 来存储当前层的节点。每次遍历时，我们记录当前层的节点和 $s$，然后将当前层的所有节点的子节点加入队列中，准备遍历下一层。我们使用变量 $mx$ 来记录当前最大的节点和，使用变量 $ans$ 来记录对应的层号。每次计算完一层的节点和后，如果 $s$ 大于 $mx$，则更新 $mx$ 和 $ans$。最后返回 $ans$ 即可。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉树的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1161.Maximum%20Level%20Sum%20of%20a%20Binary%20Tree/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxLevelSum(TreeNode root) {
                // 层号与层和天然对应层次遍历。BFS 按层取出当前队列中的全部结点并求和，同时记下更大层和对应的层号；和相等时不更新，从而保留较小层号。整棵树访问一次。
                Deque<TreeNode> q = new ArrayDeque<>();
                q.offer(root);
                // 1. 给 mx 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                int mx = Integer.MIN_VALUE;
                int i = 0;
                int ans = 0;
                while (!q.isEmpty()) {
                    ++i;
                    int s = 0;
                    // 固定本层节点数量，新入队的节点留到下一层处理。
                    for (int n = q.size(); n > 0; --n) {
                        TreeNode node = q.pollFirst();
                        // 2. 本轮对 s 的贡献是 node.val。手推时保留累加前后的两个值，检查是否多算了一次。
                        s += node.val;
                        if (node.left != null) {
                            // 3. 样例 1 中，观察本行执行后 q 的变化（节选）  [树节点(7)] → [树节点(0),树节点(7)]。
                            q.offer(node.left);
                        }
                        if (node.right != null) {
                            q.offer(node.right);
                        }
                    }
                    if (mx < s) {
                        mx = s;
                        ans = i;
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · DFS
     * 方法一需要队列存放整层结点。DFS 用数组 $s[i]$ 累加深度 $i$ 的结点值，递归栈只与树高有关。最后在 $s$ 上取最大和的最小下标，语义与 BFS 相同。 我们也可以使用 DFS 求解。我们用一个数组 $s$ 来存储每一层的节点和，数组的下标表示层数，数组的值表示节点和。我们使用 DFS 遍历二叉树，将每个节点的值加到对应层数的节点和上。最后，我们返回 $s$ 中的最大值对应的下标即可。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉树的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1161.Maximum%20Level%20Sum%20of%20a%20Binary%20Tree/README.md
     */
    public static class Method2 {
        public static class Solution {
            private List<Integer> s = new ArrayList<>();

            public int maxLevelSum(TreeNode root) {
                // 方法一需要队列存放整层结点。DFS 用数组 s[i] 累加深度 i 的结点值，递归栈只与树高有关。最后在 s 上取最大和的最小下标，语义与 BFS 相同。
                dfs(root, 0);
                // 1. 给 mx 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                int mx = Integer.MIN_VALUE;
                int ans = 0;
                for (int i = 0; i < s.size(); ++i) {
                    if (mx < s.get(i)) {
                        mx = s.get(i);
                        ans = i + 1;
                    }
                }
                return ans;
            }

            private void dfs(TreeNode root, int i) {
                // 2. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return;
                }
                if (i == s.size()) {
                    // 3. 样例 1 中，观察本行执行后 s 的变化（节选）  [1] → [1,7] → [1,7,7]。
                    s.add(root.val);
                } else {
                    s.set(i, s.get(i) + root.val);
                }
                // 4. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                dfs(root.left, i + 1);
                dfs(root.right, i + 1);
            }
        }
    }


    /**
     * 解法 3 · 哈希集合
     * 树有 n 个节点。遍历、建父映射或逐层处理的时间 O(n)，显式存储或递归栈保守上界 O(n)；只沿祖先链维护状态时为 O(h)。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1101_1200/s1161_maximum_level_sum_of_a_binary_tree/Solution.java
     */
    public static class Method3 {
        /*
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
            private List<Integer> sums;

            public int maxLevelSum(TreeNode root) {
                sums = new ArrayList<>();
                find(root, 1);
                int ans = 1;
                // 1. 给 maxv 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                int maxv = Integer.MIN_VALUE;
                for (int i = 0; i < sums.size(); i++) {
                    if (sums.get(i) > maxv) {
                        maxv = sums.get(i);
                        ans = i + 1;
                    }
                }
                return ans;
            }

            private void find(TreeNode root, int height) {
                // 2. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return;
                }
                if (sums.size() < height) {
                    // 3. 样例 1 中，观察本行执行后 sums 的变化（节选）  [1] → [1,7] → [1,7,7]。
                    sums.add(root.val);
                } else {
                    sums.set(height - 1, sums.get(height - 1) + root.val);
                }
                find(root.left, height + 1);
                find(root.right, height + 1);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1161, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1161,\"name\":\"maxLevelSum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,7,0,7,-8,null,null]],\"expected\":2},{\"inputs\":[[989,null,10250,98693,-89388,null,null,null,-32127]],\"expected\":2}]}";
}
