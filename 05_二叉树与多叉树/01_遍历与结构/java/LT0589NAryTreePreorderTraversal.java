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
 * LeetCode 589 · N 叉树的前序遍历 / N-ary Tree Preorder Traversal · Easy
 * 配套笔记  ../LT_0589_二叉树与多叉树_N_叉树的前序遍历.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,null,3,2,4,null,5,6]] → [1,3,5,6,2,4]
 * 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1399
 * https://leetcode.cn/problems/n-ary-tree-preorder-traversal/
 * 递归、迭代（栈实现）
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0589.N-ary%20Tree%20Preorder%20Traversal/README.md
 */
public class LT0589NAryTreePreorderTraversal {
    /**
     * 解法 1 · 递归
     * N 叉树前序是根、再从左到右的子树。递归按定义写即可。 先把根值放入答案，再依次递归每个孩子。空树返回空列表。每个节点访问一次。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0589.N-ary%20Tree%20Preorder%20Traversal/README.md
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
            private List<Integer> ans = new ArrayList<>();

            public List<Integer> preorder(Node root) {
                dfs(root);
                return ans;
            }

            private void dfs(Node root) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return;
                }
                // 2. 样例 1 中，观察本行执行后 ans 的变化（节选）  [1] → [1,3] → [1,3,5] → [1,3,5,6]。
                ans.add(root.val);
                for (Node child : root.children) {
                    dfs(child);
                }
            }
        }
    }

    /**
     * 解法 2 · 迭代（栈实现）
     * 方法一按定义递归前序，调用深度等于树高，一条右链会先用尽调用栈。显式栈保存尚未访问的结点：先压右孩子、再压左孩子，弹出顺序仍是根、左、右。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0589.N-ary%20Tree%20Preorder%20Traversal/README.md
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
            public List<Integer> preorder(Node root) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return Collections.emptyList();
                }
                List<Integer> ans = new ArrayList<>();
                Deque<Node> stk = new ArrayDeque<>();
                stk.push(root);
                while (!stk.isEmpty()) {
                    Node node = stk.pop();
                    // 2. 样例 1 中，观察本行执行后 ans 的变化（节选）  [1] → [1,3] → [1,3,5] → [1,3,5,6]。
                    ans.add(node.val);
                    List<Node> children = node.children;
                    for (int i = children.size() - 1; i >= 0; --i) {
                        stk.push(children.get(i));
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(589, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":589,\"name\":\"preorder\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,null,3,2,4,null,5,6]],\"expected\":[1,3,5,6,2,4]},{\"inputs\":[[1,null,2,3,4,5,null,null,6,7,null,8,null,9,10,null,null,11,null,12,null,13,null,null,14]],\"expected\":[1,2,3,6,7,11,14,4,8,12,5,9,13,10]}]}";
}
