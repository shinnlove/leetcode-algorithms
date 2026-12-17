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
 * LeetCode 314 · 二叉树的垂直遍历 / Binary Tree Vertical Order Traversal · Medium
 * 配套笔记  ../LT_0314_二叉树与多叉树_二叉树的垂直遍历.md
 * 同列按层序访问顺序输出。
 * 手算样例 1（参数列表 → 参考结果）  [[3,9,20,null,null,15,7]] → [[9],[3,15],[20],[7]]
 * 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #493
 * https://leetcode.cn/problems/binary-tree-vertical-order-traversal/
 * DFS、BFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0314.Binary%20Tree%20Vertical%20Order%20Traversal/README.md
 */
public class LT0314BinaryTreeVerticalOrderTraversal {
    /**
     * 解法 1 · DFS
     * 竖直遍历按列从左到右、列内从上到下输出。DFS 访问顺序并非层序，同一列可能先深后浅。 为此在递归中记录深度与横向偏移，按列分桶后再按深度排序。列键排序保证从左到右。 DFS 遍历二叉树，记录每个节点的值、深度，以及横向的偏移量。然后对所有节点按照横向偏移量从小到大排序，再按照深度从小到大排序，最后按照横向偏移量分组。
     * 时间复杂度 O(n log log n)，空间复杂度 O(n)。其中 n 为二叉树的节点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0314.Binary%20Tree%20Vertical%20Order%20Traversal/README.md
     */
    public static class Method1 {
        public static class Solution {
            private TreeMap<Integer, List<int[]>> d = new TreeMap<>();

            public List<List<Integer>> verticalOrder(TreeNode root) {
                // 竖直遍历按列从左到右、列内从上到下输出。DFS 访问顺序并非层序，同一列可能先深后浅。 为此在递归中记录深度与横向偏移，按列分桶后再按深度排序。列键排序保证从左到右。
                dfs(root, 0, 0);
                List<List<Integer>> ans = new ArrayList<>();
                for (List<int[]> v : d.values()) {
                    Collections.sort(v, (a, b) -> a[0] - b[0]);
                    List<Integer> t = new ArrayList<>();
                    for (int[] e : v) {
                        t.add(e[1]);
                    }
                    // 1. 样例 1 中，观察本行执行后 ans 的变化（节选）  [[9]] → [[9],[3,15]] → [[9],[3,15],[20]] → [[9],[3,15],[20],[7]]。
                    ans.add(t);
                }
                return ans;
            }

            private void dfs(TreeNode root, int depth, int offset) {
                // 2. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return;
                }
                // 3. 只有第一次遇到键 offset 才创建并写入 d，后续操作都复用同一份值。
                d.computeIfAbsent(offset, k -> new ArrayList<>()).add(new int[] {depth, root.val});
                dfs(root.left, depth + 1, offset - 1);
                // 4. 跟踪右子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                dfs(root.right, depth + 1, offset + 1);
            }
        }
    }

    /**
     * 解法 2 · BFS
     * 方法一同一列还需按深度再排序。BFS 按层推进，先入队者深度更小，列内自然有序，只需按列键排序输出。左右孩子分别带偏移 $-1$、 $+1$ 入队。 本题较好的做法应该是 BFS，从上往下逐层进行遍历。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是二叉树的结点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0314.Binary%20Tree%20Vertical%20Order%20Traversal/README.md
     */
    public static class Method2 {
        public static class Solution {
            public List<List<Integer>> verticalOrder(TreeNode root) {
                // 方法一同一列还需按深度再排序。BFS 按层推进，先入队者深度更小，列内自然有序，只需按列键排序输出。左右孩子分别带偏移 -1、 +1 入队。
                List<List<Integer>> ans = new ArrayList<>();
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return ans;
                }
                Deque<Pair<TreeNode, Integer>> q = new ArrayDeque<>();
                q.offer(new Pair<>(root, 0));
                TreeMap<Integer, List<Integer>> d = new TreeMap<>();
                while (!q.isEmpty()) {
                    // 固定本层节点数量，新入队的节点留到下一层处理。
                    for (int n = q.size(); n > 0; --n) {
                        Pair<TreeNode, Integer> p = q.pollFirst();
                        // 2. 样例 1 中，观察本行执行后 root 的变化（节选）  树节点(3) → 树节点(9) → 树节点(20) → 树节点(15)。
                        root = p.getKey();
                        int offset = p.getValue();
                        // 3. 只有第一次遇到键 offset 才创建并写入 d，后续操作都复用同一份值。
                        d.computeIfAbsent(offset, k -> new ArrayList()).add(root.val);
                        if (root.left != null) {
                            q.offer(new Pair<>(root.left, offset - 1));
                        }
                        if (root.right != null) {
                            q.offer(new Pair<>(root.right, offset + 1));
                        }
                    }
                }
                return new ArrayList<>(d.values());
            }
        }

        public static class Pair<K,V> {
            private final K key; private final V value;
            public Pair(K key,V value) { this.key=key;this.value=value; }
            public K getKey() { return key; }
            public V getValue() { return value; }
            public boolean equals(Object o) { if (!(o instanceof Pair)) return false; Pair<?,?> p=(Pair<?,?>)o; return Objects.equals(key,p.key)&&Objects.equals(value,p.value); }
            public int hashCode() { return Objects.hash(key,value); }
        }
    }


    /**
     * 解法 3 · 广度优先搜索 + 排序
     * We assign each node a column index where the root is at column `0`, left children are at `column - 1`, and right children are at `column + 1`. Using BFS ensures we visit nodes level by level, so nodes in the same column appear in top-to-bottom order. We group nodes by their column index and sort the columns to get the final result.
     * 时间: O(n log n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/binary-tree-vertical-order-traversal.md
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
            public List<List<Integer>> verticalOrder(TreeNode root) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) return new ArrayList<>();

                Map<Integer, List<Integer>> cols = new TreeMap<>();
                Queue<Pair<TreeNode, Integer>> queue = new LinkedList<>();
                queue.offer(new Pair<>(root, 0));

                while (!queue.isEmpty()) {
                    Pair<TreeNode, Integer> p = queue.poll();
                    // 2. 样例 1 中，观察本行执行后 node 的变化（节选）  树节点(3) → 树节点(9) → 树节点(20) → 树节点(15)。
                    TreeNode node = p.getKey();
                    int pos = p.getValue();

                    // 3. 只有第一次遇到键 pos 才创建并写入 cols，后续操作都复用同一份值。
                    cols.computeIfAbsent(pos, k -> new ArrayList<>()).add(node.val);

                    if (node.left != null) queue.offer(new Pair<>(node.left, pos - 1));
                    if (node.right != null) queue.offer(new Pair<>(node.right, pos + 1));
                }

                return new ArrayList<>(cols.values());
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(314, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":314,\"name\":\"verticalOrder\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,9,20,null,null,15,7]],\"expected\":[[9],[3,15],[20],[7]]},{\"inputs\":[[3,9,8,4,0,1,7]],\"expected\":[[4],[9],[3,0,1],[8],[7]]},{\"inputs\":[[1,2,3,4,10,9,11,null,5,null,null,null,null,null,null,null,6]],\"expected\":[[4],[2,5],[1,10,9,6],[3],[11]]}]}";
}
