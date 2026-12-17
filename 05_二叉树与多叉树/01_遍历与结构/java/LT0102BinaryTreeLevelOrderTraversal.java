package com.shinnlove.springall.algorithm.leetcode.tree_05.traversal;

import com.shinnlove.springall.algorithm.leetcode.support.*;
import java.math.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;

/**
 * LeetCode 102 · 二叉树的层序遍历 / Binary Tree Level Order Traversal · Medium
 * 配套笔记  ../LT_0102_二叉树与多叉树_二叉树的层序遍历.md
 * 按当前队列大小分层。
 * 手算样例 1（参数列表 → 参考结果）  [[3,9,20,null,null,15,7]] → [[3],[9,20],[15,7]]
 * 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #66
 * https://leetcode.cn/problems/binary-tree-level-order-traversal/
 * BFS、深度优先搜索、按目标深度分别做限深 DFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0102.Binary%20Tree%20Level%20Order%20Traversal/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/level-order-traversal-of-binary-tree.md
 * 本版依据题面独立实现
 */
public class LT0102BinaryTreeLevelOrderTraversal {
    /**
     * 解法 1 · BFS
     * 题目要按层输出节点值。深度优先也能按深度分组，先访问左子树即可保留各层从左到右的顺序。 $n ≤ 2000$，一层最多 $O(n)$ 个节点。 广度优先天然按层扩张：队列中当前一批节点恰为一层，出队时收集取值并压入孩子，即可得到从左到右的一层结果。 我们可以使用 BFS 的方法来解决这道题。首先将根节点入队，然后不断地进行以下操作，直到队列为空： - 遍历当前队列中的所有节点，将它们的值存储到一个临时数组 $t$ 中，然后将它们的孩子节点入队。 - 将临时数组 $t$ 存储到答案数组中。 最后返回答案数组即可。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0102.Binary%20Tree%20Level%20Order%20Traversal/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<List<Integer>> levelOrder(TreeNode root) {
                // 题目要按层输出节点值。深度优先也能按深度分组，先访问左子树即可保留各层从左到右的顺序。 n \le 2000，一层最多 O(n) 个节点。 广度优先天然按层扩张：队列中当前一批节点恰为一层，出队时收集取值并压入孩子，即可得到从左到右的一层结果。
                List<List<Integer>> ans = new ArrayList<>();
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return ans;
                }
                Deque<TreeNode> q = new ArrayDeque<>();
                q.offer(root);
                while (!q.isEmpty()) {
                    List<Integer> t = new ArrayList<>();
                    // 固定本层节点数量，新入队的节点留到下一层处理。
                    for (int n = q.size(); n > 0; --n) {
                        TreeNode node = q.poll();
                        t.add(node.val);
                        if (node.left != null) {
                            // 2. 样例 1 中，观察本行执行后 q 的变化（节选）  [树节点(9)] → [树节点(15)]。
                            q.offer(node.left);
                        }
                        if (node.right != null) {
                            q.offer(node.right);
                        }
                    }
                    ans.add(t);
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 深度优先搜索
     * Level order traversal means visiting the tree level by level, from top to bottom. With DFS, instead of using a queue, we use recursion and pass the current depth. Each time we reach a node: - If this is the first time visiting this depth, create a new list for that level. - Add the node's value to the list for that depth. - Recursively explore left and right children with `depth + 1`.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/level-order-traversal-of-binary-tree.md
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
            List<List<Integer>> res = new ArrayList<>();

            public List<List<Integer>> levelOrder(TreeNode root) {
                dfs(root, 0);
                return res;
            }

            private void dfs(TreeNode node, int depth) {
                // 1. 处理 node 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (node == null) {
                    return;
                }

                if (res.size() == depth) {
                    // 2. 样例 1 中，观察本行执行后 res 的变化（节选）  [[]] → [[3],[]] → [[3],[9,20],[]]。
                    res.add(new ArrayList<>());
                }

                res.get(depth).add(node.val);
                // 3. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                dfs(node.left, depth + 1);
                dfs(node.right, depth + 1);
            }
        }
    }

    /**
     * 解法 3 · 按目标深度分别做限深 DFS
     * 逐次枚举要收集的深度。搜索到目标深度就输出并返回，天然维持同层从左到右的顺序。它用重复扫描换掉了宽度可能很大的 BFS 队列。
     * 树高 h，最坏 O(nh) 时间，辅助 O(h)，另计返回列表。
     * 本版依据题面独立实现
     */
    public static class Method3 {
        public static class Solution {
            private void collect(TreeNode u,int depth,List<Integer> layer){
                // 处理 u 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if(u==null)return;if(depth==0){layer.add(u.val);return;}
                collect(u.left,depth-1,layer);collect(u.right,depth-1,layer);
            }
            public List<List<Integer>> levelOrder(TreeNode root){
                List<List<Integer>> result=new ArrayList<>();for(int d=0;;d++){
                    List<Integer> layer=new ArrayList<>();collect(root,d,layer);if(layer.isEmpty())return result;result.add(layer);}
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(102, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":102,\"name\":\"levelOrder\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,9,20,null,null,15,7]],\"expected\":[[3],[9,20],[15,7]]},{\"inputs\":[[1]],\"expected\":[[1]]},{\"inputs\":[[]],\"expected\":[]}]}";
}
