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
 * LeetCode 1490 · 克隆 N 叉树 / Clone N-ary Tree · Medium
 * 配套笔记  ../LT_1490_二叉树与多叉树_克隆_N_叉树.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,null,3,2,4,null,5,6]] → [1,null,3,2,4,null,5,6]
 * 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1714
 * https://leetcode.cn/problems/clone-n-ary-tree/
 * 递归、DFS with Iteration、BFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1490.Clone%20N-ary%20Tree/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/clone-n-ary-tree.md
 */
public class LT1490CloneNAryTree {
    /**
     * 解法 1 · 递归
     * N 叉树无随机指针，深拷贝即复制结点值并递归复制全部孩子。结点至多 $10^4$，一次遍历即可。空结点返回空。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为 N 叉树的节点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1490.Clone%20N-ary%20Tree/README.md
     */
    public static class Method1 {
        /*
        // Definition for a Node.
        public static class Node {
            public int val;
            public List<Node> children;


            public Node() {
                children = new ArrayList<Node>();
            }

            public Node(int _val) {
                val = _val;
                children = new ArrayList<Node>();
            }

            public Node(int _val,ArrayList<Node> _children) {
                val = _val;
                children = _children;
            }
        };
        */

        public static class Solution {
            public Node cloneTree(Node root) {
                // 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return null;
                }
                ArrayList<Node> children = new ArrayList<>();
                for (Node child : root.children) {
                    children.add(cloneTree(child));
                }
                return new Node(root.val, children);
            }
        }
    }

    /**
     * 解法 2 · DFS with 迭代推进
     * We can avoid recursion by using an explicit stack. We maintain pairs of (original node, cloned node) on the stack. When we pop a pair, we iterate through the original node's children, create cloned children, link them to the cloned parent, and push the new pairs onto the stack for further processing.
     * 时间: O(M) 空间: O(log_{n}{M})
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/clone-n-ary-tree.md
     */
    public static class Method2 {
        public static class Solution {
            public Node cloneTree(Node root) {
                // 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return root;
                }

                Node newRoot = new Node(root.val);

                // Here we used the ArrayDeque instead of the Queue class,
                // which is a more efficient implementation of queue data structure.
                Deque<Node[]> stack = new ArrayDeque<>();

                // Starting point to kick off the DFS visits.
                stack.addLast(new Node[]{root, newRoot});

                while (!stack.isEmpty()) {
                    Node[] nodePair = stack.pop();
                    Node oldNode = nodePair[0];
                    Node newNode = nodePair[1];
                    for (Node childNode : oldNode.children) {
                        Node newChildNode = new Node(childNode.val);

                        // Make a copy for each child node.
                        newNode.children.add(newChildNode);

                        // Schedule a visit to copy the child nodes of each child node.
                        stack.push(new Node[]{childNode, newChildNode});
                    }
                }

                return newRoot;
            }
        }
    }

    /**
     * 解法 3 · BFS
     * Instead of depth-first traversal with a stack, we can use breadth-first traversal with a queue. This processes nodes level by level. The logic is the same as the iterative DFS approach, but we use a queue instead of a stack, removing from the front instead of the back.
     * 时间: O(M) 空间: O(M)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/clone-n-ary-tree.md
     */
    public static class Method3 {
        public static class Solution {
            public Node cloneTree(Node root) {
                // 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return root;
                }

                Node newRoot = new Node(root.val);

                // Starting point to kick off the BFS visits.
                // Here we used the ArrayDeque instead of the Queue class,
                // which is a more efficient implementation of queue data structure.
                Deque<Node[]> queue = new ArrayDeque<>();
                queue.addLast(new Node[]{root, newRoot});

                while (!queue.isEmpty()) {
                    Node[] nodePair = queue.removeFirst();

                    Node oldNode = nodePair[0];
                    Node newNode = nodePair[1];
                    for (Node childNode : oldNode.children) {
                        Node newChildNode = new Node(childNode.val);

                        // Make a copy for each child node.
                        newNode.children.add(newChildNode);

                        // Schedule a visit to copy the child nodes of each child node.
                        queue.addLast(new Node[]{childNode, newChildNode});
                    }
                }

                return newRoot;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1490, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1490,\"name\":\"cloneTree\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,null,3,2,4,null,5,6]],\"expected\":[1,null,3,2,4,null,5,6]},{\"inputs\":[[1,null,2,3,4,5,null,null,6,7,null,8,null,9,10,null,null,11,null,12,null,13,null,null,14]],\"expected\":[1,null,2,3,4,5,null,null,6,7,null,8,null,9,10,null,null,11,null,12,null,13,null,null,14]}]}";
}
