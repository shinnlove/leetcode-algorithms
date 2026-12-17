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
 * LeetCode 1361 · 验证二叉树 / Validate Binary Tree Nodes · Medium
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1224
 * https://leetcode.cn/problems/validate-binary-tree-nodes/
 * 并查集、入度统计 + BFS、深度优先搜索
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1361.Validate%20Binary%20Tree%20Nodes/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/validate-binary-tree-nodes.md
 */
public class LT1361ValidateBinaryTreeNodes {
    public boolean validateBinaryTreeNodes(int n, int[] leftChild, int[] rightChild) {
        return new Method1.Solution().validateBinaryTreeNodes(n, leftChild, rightChild);
    }

    public boolean validateBinaryTreeNodesV2(int n, int[] leftChild, int[] rightChild) {
        return new Method2.Solution().validateBinaryTreeNodes(n, leftChild, rightChild);
    }

    public boolean validateBinaryTreeNodesV3(int n, int[] leftChild, int[] rightChild) {
        return new Method3.Solution().validateBinaryTreeNodes(n, leftChild, rightChild);
    }

    /**
     * 解法 1 · 并查集
     * 左右孩子数组描述 $n$ 个节点，判断是否恰为一棵二叉树。非法情形是多父、成环或不止一个连通块。并查集在连边时检测：孩子已有父、或两端已连通（成环）则失败；成功则合并并减少分量。最后分量必须为 $1$。
     * 时间复杂度 O(n α(n))，空间复杂度 O(n)。其中 n 为节点个数，而 α(n) 为阿克曼函数的反函数，即反阿克曼函数，其值小于 5。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1361.Validate%20Binary%20Tree%20Nodes/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int[] p;

            public boolean validateBinaryTreeNodes(int n, int[] leftChild, int[] rightChild) {
                p = new int[n];
                for (int i = 0; i < n; ++i) {
                    p[i] = i;
                }
                boolean[] vis = new boolean[n];
                for (int i = 0, m = n; i < m; ++i) {
                    for (int j : new int[] {leftChild[i], rightChild[i]}) {
                        if (j != -1) {
                            if (vis[j] || find(i) == find(j)) {
                                return false;
                            }
                            p[find(i)] = find(j);
                            vis[j] = true;
                            --n;
                        }
                    }
                }
                return n == 1;
            }

            private int find(int x) {
                if (p[x] != x) {
                    p[x] = find(p[x]);
                }
                return p[x];
            }
        }
    }

    /**
     * 解法 2 · 入度统计 + BFS
     * 并查集要维护父标记与分量。改为先数入度：没有入度 $0$ 则无根；有则从该根 BFS，遇已访问孩子说明多父或环，最后访问数须等于 $n$。无需并查数组。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为节点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1361.Validate%20Binary%20Tree%20Nodes/README.md
     */
    public static class Method2 {
        public static class Solution {
            public boolean validateBinaryTreeNodes(int n, int[] leftChild, int[] rightChild) {
                int[] indeg = new int[n];
                for (int c : leftChild) {
                    if (c != -1) {
                        indeg[c]++;
                    }
                }
                for (int c : rightChild) {
                    if (c != -1) {
                        indeg[c]++;
                    }
                }

                int root = -1;
                for (int i = 0; i < n; i++) {
                    if (indeg[i] == 0) {
                        root = i;
                        break;
                    }
                }
                if (root == -1) {
                    return false;
                }

                Deque<Integer> q = new ArrayDeque<>();
                q.add(root);
                Set<Integer> vis = new HashSet<>();
                vis.add(root);

                while (!q.isEmpty()) {
                    // 从队首取出待扩展状态；新发现的状态从队尾加入。
                    int i = q.poll();
                    int j = leftChild[i];
                    if (j != -1) {
                        if (vis.contains(j)) {
                            return false;
                        }
                        vis.add(j);
                        q.add(j);
                    }

                    j = rightChild[i];
                    if (j != -1) {
                        if (vis.contains(j)) {
                            return false;
                        }
                        vis.add(j);
                        q.add(j);
                    }
                }

                return vis.size() == n;
            }
        }
    }

    /**
     * 解法 3 · 深度优先搜索
     * A valid binary tree must have exactly one root (a node with no parent), every other node must have exactly one parent, and all nodes must be reachable from the root without cycles. The key insight is that we can identify the root as the only node that never appears as a child, then use DFS to verify that we can reach all n nodes without revisiting any node.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/validate-binary-tree-nodes.md
     */
    public static class Method3 {
        public static class Solution {
            private Set<Integer> visit;

            public boolean validateBinaryTreeNodes(int n, int[] leftChild, int[] rightChild) {
                Set<Integer> hasParent = new HashSet<>();
                for (int c : leftChild) if (c != -1) hasParent.add(c);
                for (int c : rightChild) if (c != -1) hasParent.add(c);
                if (hasParent.size() == n) return false;

                int root = -1;
                for (int i = 0; i < n; i++) {
                    if (!hasParent.contains(i)) {
                        root = i;
                        break;
                    }
                }
                visit = new HashSet<>();
                return dfs(root, leftChild, rightChild) && visit.size() == n;
            }

            private boolean dfs(int i, int[] leftChild, int[] rightChild) {
                if (i == -1) return true;
                if (visit.contains(i)) return false;
                visit.add(i);
                return dfs(leftChild[i], leftChild, rightChild) &&
                       dfs(rightChild[i], leftChild, rightChild);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1361, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1361,\"name\":\"validateBinaryTreeNodes\",\"systemdesign\":false,\"examples\":[{\"inputs\":[4,[1,-1,3,-1],[2,-1,-1,-1]],\"expected\":true},{\"inputs\":[4,[1,-1,3,-1],[2,3,-1,-1]],\"expected\":false},{\"inputs\":[2,[1,0],[-1,-1]],\"expected\":false}]}";
}
