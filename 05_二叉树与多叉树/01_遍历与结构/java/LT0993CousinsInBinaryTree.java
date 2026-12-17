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
 * LeetCode 993 · 二叉树的堂兄弟节点 / Cousins in Binary Tree · Easy
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #663
 * https://leetcode.cn/problems/cousins-in-binary-tree/
 * BFS、DFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0993.Cousins%20in%20Binary%20Tree/README.md
 */
public class LT0993CousinsInBinaryTree {
    /**
     * 解法 1 · BFS
     * 堂兄弟深度相同且父结点不同。层序时一并带上父结点，遇到 $x,y$ 记下父与层，整层扫完后比较即可。 我们定义一个队列 $q$，队列中存储的是节点和其父节点。初始时，将根节点和空节点放入队列中。 每次从队列中取出一个节点，如果该节点的值为 $x$ 或 $y$，则记录该节点的父节点和深度。如果该节点的左右子节点不为空，则将左右子节点和该节点放入队列中。 当队列中所有节点都处理完毕后，如果 $x$ 和 $y$ 的深度相同且父节点不同，则返回 $true$，否则返回 $false$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0993.Cousins%20in%20Binary%20Tree/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean isCousins(TreeNode root, int x, int y) {
                Deque<TreeNode[]> q = new ArrayDeque<>();
                q.offer(new TreeNode[] {root, null});
                int d1 = 0, d2 = 0;
                TreeNode p1 = null, p2 = null;
                for (int depth = 0; !q.isEmpty(); ++depth) {
                    for (int n = q.size(); n > 0; --n) {
                        // 从队首取出待扩展状态；新发现的状态从队尾加入。
                        TreeNode[] t = q.poll();
                        TreeNode node = t[0], parent = t[1];
                        if (node.val == x) {
                            d1 = depth;
                            p1 = parent;
                        } else if (node.val == y) {
                            d2 = depth;
                            p2 = parent;
                        }
                        if (node.left != null) {
                            q.offer(new TreeNode[] {node.left, node});
                        }
                        if (node.right != null) {
                            q.offer(new TreeNode[] {node.right, node});
                        }
                    }
                }
                return p1 != p2 && d1 == d2;
            }
        }
    }

    /**
     * 解法 2 · DFS
     * BFS 按层推进。DFS 同样可以：递归时传入父结点与深度，找到 $x,y$ 后比较父与深度是否满足堂兄弟定义。 我们设计一个函数 $dfs(root, parent, depth)$，表示从根节点 $root$ 出发，其父节点为 $parent$，深度为 $depth$，进行深度优先搜索。 在函数中，我们首先判断当前节点是否为空，如果为空，则直接返回。如果当前节点的值为 $x$ 或 $y$，则记录该节点的父节点和深度。然后对当前节点的左右子节点分别调用函数 $dfs$，其中父节点为当前节点，深度为当前深度加 $1$。即 $dfs(root.left, root, depth + 1)$ 和 $dfs(root.right, root, depth + 1)$。 当整棵二叉树遍历完毕后，如果 $x$ 和 $y$ 的深度相同且父节点不同，则返回 $true$，否则返回 $false$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0993.Cousins%20in%20Binary%20Tree/README.md
     */
    public static class Method2 {
        public static class Solution {
            private int x, y;
            private int d1, d2;
            private TreeNode p1, p2;

            public boolean isCousins(TreeNode root, int x, int y) {
                this.x = x;
                this.y = y;
                dfs(root, null, 0);
                return p1 != p2 && d1 == d2;
            }

            private void dfs(TreeNode root, TreeNode parent, int depth) {
                if (root == null) {
                    return;
                }
                if (root.val == x) {
                    d1 = depth;
                    p1 = parent;
                } else if (root.val == y) {
                    d2 = depth;
                    p2 = parent;
                }
                dfs(root.left, root, depth + 1);
                dfs(root.right, root, depth + 1);
            }
        }
    }


    /**
     * 解法 3 · 逐项维护状态
     * 完整实现位于本题的 Java 文件。返回处 `return root.left.val == x && root.right.val == y` 给出了这一版最终取值的位置。
     * 树有 n 个节点。遍历、建父映射或逐层处理的时间 O(n)，显式存储或递归栈保守上界 O(n)；只沿祖先链维护状态时为 O(h)。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0901_1000/s0993_cousins_in_binary_tree/Solution.java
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
            public boolean isCousins(TreeNode root, int x, int y) {
                return !isSiblings(root, x, y) && isSameLevels(root, x, y);
            }

            private boolean isSameLevels(TreeNode root, int x, int y) {
                return findLevel(root, x, 0) == findLevel(root, y, 0);
            }

            private int findLevel(TreeNode root, int x, int level) {
                if (root == null) {
                    return -1;
                }
                if (root.val == x) {
                    return level;
                }
                int leftLevel = findLevel(root.left, x, level + 1);
                if (leftLevel == -1) {
                    return findLevel(root.right, x, level + 1);
                } else {
                    return leftLevel;
                }
            }

            private boolean isSiblings(TreeNode root, int x, int y) {
                if (root == null) {
                    return false;
                }
                // Check children first
                boolean leftSubTreeContainsCousins = isSiblings(root.left, x, y);
                boolean rightSubTreeContainsCousins = isSiblings(root.right, x, y);
                if (leftSubTreeContainsCousins || rightSubTreeContainsCousins) {
                    return true;
                }
                if (root.left == null || root.right == null) {
                    return false;
                }
                // Check for siblings at parent
                return root.left.val == x && root.right.val == y
                        || root.right.val == x && root.left.val == y;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(993, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":993,\"name\":\"isCousins\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,4],4,3],\"expected\":false},{\"inputs\":[[1,2,3,null,4,null,5],5,4],\"expected\":true},{\"inputs\":[[1,2,3,null,4],2,3],\"expected\":false}]}";
}
