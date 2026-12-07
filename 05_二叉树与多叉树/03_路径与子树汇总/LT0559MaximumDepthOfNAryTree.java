package com.shinnlove.springall.algorithm.leetcode.tree_05.paths;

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
 * LeetCode 559 · N 叉树的最大深度 / Maximum Depth of N-ary Tree · Easy
 * 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #1732
 * https://leetcode.cn/problems/maximum-depth-of-n-ary-tree/
 * 递归
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0559.Maximum%20Depth%20of%20N-ary%20Tree/README.md
 */
public class LT0559MaximumDepthOfNAryTree {
    /**
     * 解法 1 · 递归
     * N 叉树深度是根到最深叶子的边数加一。与二叉树相同，取所有孩子深度的最大值再加一。 空节点深度为 $0$。遍历 `children` 递归求深度，维护最大值。每个节点访问一次。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为节点的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0559.Maximum%20Depth%20of%20N-ary%20Tree/README.md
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
            public int maxDepth(Node root) {
                if (root == null) {
                    return 0;
                }
                int mx = 0;
                for (Node child : root.children) {
                    mx = Math.max(mx, maxDepth(child));
                }
                return 1 + mx;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(559, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":559,\"name\":\"maxDepth\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,null,3,2,4,null,5,6]],\"expected\":3},{\"inputs\":[[1,null,2,3,4,5,null,null,6,7,null,8,null,9,10,null,null,11,null,12,null,13,null,null,14]],\"expected\":5}]}";
}
