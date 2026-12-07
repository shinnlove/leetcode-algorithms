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
 * LeetCode 429 · N 叉树的层序遍历 / N-ary Tree Level Order Traversal · Medium
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1771
 * https://leetcode.cn/problems/n-ary-tree-level-order-traversal/
 * BFS、DFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0429.N-ary%20Tree%20Level%20Order%20Traversal/README.md
 */
public class LT0429NAryTreeLevelOrderTraversal {
    /**
     * 解法 1 · BFS
     * 层序结果按层分组。深度优先若不分层，会把不同层的值混在一起。 队列记录当前层：每次先记下队长，弹出这些节点写入本层列表，并把它们的孩子入队。空根返回空列表。 用队长界定一层，保证同一层从左到右，且孩子在下一轮才被处理。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为 N 叉树的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0429.N-ary%20Tree%20Level%20Order%20Traversal/README.md
     */
    public static class Method1 {
        /*
        // Definition for a Node.
        public static class Node {
            public int val;
            public List<Node> children;

            public Node() {}

            public Node(int _val) {
                val = _val;
            }

            public Node(int _val, List<Node> _children) {
                val = _val;
                children = _children;
            }
        };
        */

        public static class Solution {
            public List<List<Integer>> levelOrder(Node root) {
                List<List<Integer>> ans = new ArrayList<>();
                if (root == null) {
                    return ans;
                }
                Deque<Node> q = new ArrayDeque<>();
                q.offer(root);
                while (!q.isEmpty()) {
                    List<Integer> t = new ArrayList<>();
                    for (int n = q.size(); n > 0; --n) {
                        // 从队首取出待扩展状态；新发现的状态从队尾加入。
                        root = q.poll();
                        t.add(root.val);
                        q.addAll(root.children);
                    }
                    ans.add(t);
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · DFS
     * 方法一依赖队列。若按深度递归，把节点值追加到 $ans[i]$，层数不足时先扩一层，同样能得到层序。 少一个队列，递归栈承担层信息；同一层仍按孩子从左到右的访问顺序写入。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为 N 叉树的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0429.N-ary%20Tree%20Level%20Order%20Traversal/README.md
     */
    public static class Method2 {
        /*
        // Definition for a Node.
        public static class Node {
            public int val;
            public List<Node> children;

            public Node() {}

            public Node(int _val) {
                val = _val;
            }

            public Node(int _val, List<Node> _children) {
                val = _val;
                children = _children;
            }
        };
        */

        public static class Solution {
            private List<List<Integer>> ans = new ArrayList<>();

            public List<List<Integer>> levelOrder(Node root) {
                dfs(root, 0);
                return ans;
            }

            private void dfs(Node root, int i) {
                if (root == null) {
                    return;
                }
                if (ans.size() <= i) {
                    ans.add(new ArrayList<>());
                }
                ans.get(i++).add(root.val);
                for (Node child : root.children) {
                    dfs(child, i);
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(429, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":429,\"name\":\"levelOrder\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,null,3,2,4,null,5,6]],\"expected\":[[1],[3,2,4],[5,6]]},{\"inputs\":[[1,null,2,3,4,5,null,null,6,7,null,8,null,9,10,null,null,11,null,12,null,13,null,null,14]],\"expected\":[[1],[2,3,4,5],[6,7,8,9,10],[11,12,13],[14]]}]}";
}
