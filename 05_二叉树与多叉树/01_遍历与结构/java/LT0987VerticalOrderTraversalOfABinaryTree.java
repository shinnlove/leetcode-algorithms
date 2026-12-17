package com.shinnlove.springall.algorithm.leetcode.tree_05.traversal;
import java.util.ArrayList;
import java.util.Map;
import java.util.Queue;
import java.util.TreeMap;
import java.util.List;
import java.util.PriorityQueue;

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
 * LeetCode 987 · 二叉树的垂序遍历 / Vertical Order Traversal of a Binary Tree · Hard
 * 配套笔记  ../LT_0987_二叉树与多叉树_二叉树的垂序遍历.md
 * 同列同行还需按值排序，不能直接照搬 314。
 * 手算样例 1（参数列表 → 参考结果）  [[3,9,20,null,null,15,7]] → [[9],[3,15],[20],[7]]
 * 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #358
 * https://leetcode.cn/problems/vertical-order-traversal-of-a-binary-tree/
 * DFS + 排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0987.Vertical%20Order%20Traversal%20of%20a%20Binary%20Tree/README.md
 */
public class LT0987VerticalOrderTraversalOfABinaryTree {
    /**
     * 解法 1 · DFS + 排序
     * 按列从左到右输出结点，同列先按行、再按值排序。DFS 记下 $(col,row,val)$，一次排序即可按题目规定的三关键字分组输出。 我们设计一个函数 $dfs(root, i, j)$，其中 $i$ 和 $j$ 表示当前节点的行和列。我们可以通过深度优先搜索的方式，将节点的行和列信息记录下来，存储在一个数组或列表 $nodes$ 中，然后对 $nodes$ 按照列、行、值的顺序进行排序。 接着，我们遍历 $nodes$，将相同列的节点值放到同一个列表中，最后返回这些列表。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是二叉树的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0987.Vertical%20Order%20Traversal%20of%20a%20Binary%20Tree/README.md
     */
    public static class Method1 {
        public static class Solution {
            private List<int[]> nodes = new ArrayList<>();

            public List<List<Integer>> verticalTraversal(TreeNode root) {
                // 按列从左到右输出结点，同列先按行、再按值排序。DFS 记下 (col,row,val)，一次排序即可按题目规定的三关键字分组输出。
                dfs(root, 0, 0);
                Collections.sort(nodes, (a, b) -> {
                    if (a[0] != b[0]) {
                        return Integer.compare(a[0], b[0]);
                    }
                    if (a[1] != b[1]) {
                        return Integer.compare(a[1], b[1]);
                    }
                    return Integer.compare(a[2], b[2]);
                });
                List<List<Integer>> ans = new ArrayList<>();
                int prev = -2000;
                for (int[] node : nodes) {
                    int j = node[0], val = node[2];
                    if (prev != j) {
                        // 1. 样例 1 中，观察本行执行后 ans 的变化（节选）  [[]] → [[9],[]] → [[9],[3,15],[]] → [[9],[3,15],[20],[]]。
                        ans.add(new ArrayList<>());
                        prev = j;
                    }
                    ans.get(ans.size() - 1).add(val);
                }

                return ans;
            }

            private void dfs(TreeNode root, int i, int j) {
                // 2. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return;
                }
                nodes.add(new int[] {j, i, root.val});
                // 3. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                dfs(root.left, i + 1, j - 1);
                dfs(root.right, i + 1, j + 1);
            }
        }
    }


    /**
     * 解法 2 · 优先队列、队列
     * n 个元素排序 O(n log n)，随后线性扫描或每项 O(log n) 的查找。辅助 O(n) 上界；按字符串排序时另计每次键比较的长度。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0901_1000/s0987_vertical_order_traversal_of_a_binary_tree/Solution.java
     */
    public static class Method2 {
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
            private static class Node {
                int row;
                int val;

                Node(int row, int val) {
                    this.row = row;
                    this.val = val;
                }
            }

            public List<List<Integer>> verticalTraversal(TreeNode root) {
                TreeMap<Integer, Queue<Node>> map = new TreeMap<>();
                helper(root, map, 0, 0);
                List<List<Integer>> ret = new ArrayList<>();
                for (Map.Entry<Integer, Queue<Node>> entry : map.entrySet()) {
                    List<Integer> list = new ArrayList<>();
                    // 1. 样例 1 中，观察本行执行后 ret 的变化（节选）  [[]] → [[9],[]] → [[9],[3,15],[]] → [[9],[3,15],[20],[]]。
                    ret.add(list);
                    Queue<Node> q = entry.getValue();
                    while (!q.isEmpty()) {
                        list.add(q.poll().val);
                    }
                }
                return ret;
            }

            private void helper(TreeNode cur, TreeMap<Integer, Queue<Node>> map, int r, int c) {
                // 2. 处理 cur 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (cur == null) {
                    return;
                }
                map.putIfAbsent(
                        c, new PriorityQueue<>((a, b) -> a.row != b.row ? a.row - b.row : a.val - b.val));
                map.get(c).add(new Node(r, cur.val));
                helper(cur.left, map, r + 1, c - 1);
                helper(cur.right, map, r + 1, c + 1);
            }
        }
    }

    /**
     * 解法 3 · 哈希表、排序、队列
     * n 个元素排序 O(n log n)，随后线性扫描或每项 O(log n) 的查找。辅助 O(n) 上界；按字符串排序时另计每次键比较的长度。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_987.java
     */
    public static class Method3 {
        public static class Solution {

        /*
         * My completely original solution on 6/13/2024.
         */
        public List<List<Integer>> verticalTraversal(TreeNode root) {
            TreeMap<Integer, List<NodeWithCoords>> map = new TreeMap<>();
            Queue<NodeWithCoords> q = new LinkedList<>();
            q.offer(new NodeWithCoords(root, 0, 0));
            while (!q.isEmpty()) {
                // 样例 1 中，观察本行执行后 size 的变化（节选）  1 → 2 → 2。
                int size = q.size();
                for (int i = 0; i < size; i++) {
                    NodeWithCoords curr = q.poll();
                    int col = curr.col;
                    int row = curr.row;
                    List<NodeWithCoords> list = map.getOrDefault(col, new ArrayList<>());
                    list.add(curr);
                    map.put(col, list);
                    if (curr.node.left != null) {
                        q.offer(new NodeWithCoords(curr.node.left, row + 1, col - 1));
                    }
                    if (curr.node.right != null) {
                        q.offer(new NodeWithCoords(curr.node.right, row + 1, col + 1));
                    }
                }
            }
            List<List<Integer>> result = new ArrayList<>();
            for (Integer key : map.keySet()) {
                List<NodeWithCoords> list = map.get(key);
                Collections.sort(
                        list,
                        (a, b) -> {
                            if (a.row != b.row) {
                                return a.row - b.row;
                            } else if (a.col != b.col) {
                                return a.col - b.col;
                            } else {
                                return a.node.val - b.node.val;
                            }
                        });
                List<Integer> intList = new ArrayList<>();
                for (NodeWithCoords nodeWithCoords : list) {
                    intList.add(nodeWithCoords.node.val);
                }
                result.add(intList);
            }
            return result;
        }

        public static class NodeWithCoords {
            TreeNode node;
            int row;
            int col;

            public NodeWithCoords(TreeNode node, int row, int col) {
                this.node = node;
                this.row = row;
                this.col = col;
            }
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(987, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":987,\"name\":\"verticalTraversal\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,9,20,null,null,15,7]],\"expected\":[[9],[3,15],[20],[7]]},{\"inputs\":[[1,2,3,4,5,6,7]],\"expected\":[[4],[2],[1,5,6],[3],[7]]},{\"inputs\":[[1,2,3,4,6,5,7]],\"expected\":[[4],[2],[1,5,6],[3],[7]]}]}";
}
