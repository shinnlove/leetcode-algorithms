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
 * LeetCode 1506 · 找到 N 叉树的根节点 / Find Root of N-Ary Tree · Medium
 * 配套笔记  ../LT_1506_二叉树与多叉树_找到_N_叉树的根节点.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,null,3,2,4,null,5,6]] → [1,null,3,2,4,null,5,6]
 * 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1151
 * https://leetcode.cn/problems/find-root-of-n-ary-tree/
 * 位运算、O(n) Space
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1506.Find%20Root%20of%20N-Ary%20Tree/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-root-of-n-ary-tree.md
 */
public class LT1506FindRootOfNAryTree {
    /**
     * 解法 1 · 位运算
     * 给定一棵 $N$ 叉树的全部节点，求根。根在列表中只出现一次，其余节点还会作为某个父亲的孩子再出现一次。用哈希表记录所有孩子后，列表中未出现在孩子集合里的节点即为根，但需要额外线性空间。 每个非根值出现偶数次、根值出现奇数次，异或恰好消去成对出现的值。遍历每个节点及其孩子，将全部值异或到 $x$，再在列表中找回值为 $x$ 的节点即可，额外空间为常数。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 tree 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1506.Find%20Root%20of%20N-Ary%20Tree/README.md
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
            public Node findRoot(List<Node> tree) {
                int x = 0;
                for (Node node : tree) {
                    x ^= node.val;
                    for (Node child : node.children) {
                        x ^= child.val;
                    }
                }
                for (int i = 0;; ++i) {
                    if (tree.get(i).val == x) {
                        return tree.get(i);
                    }
                }
            }
        }
    }

    /**
     * 解法 2 · O(n) Space
     * The root of a tree is the only node that is never a child of any other node. By collecting all child nodes into a set, we can identify the root as the node whose value does not appear in the set. Every non-root node will appear exactly once as someone's child, but the root never will.
     * 时间: O(N) 空间: O(N)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-root-of-n-ary-tree.md
     */
    public static class Method2 {
        public static class Solution {
            public Node findRoot(List<Node> tree) {
                // set that contains all the child nodes.
                HashSet<Integer> seen = new HashSet<Integer>();

                // add all the child nodes into the set
                for (Node node : tree) {
                    for (Node child : node.children)
                        // we could either add the value or the node itself.
                        seen.add(child.val);
                }

                Node root = null;
                // find the node that is not in the child node set.
                for (Node node : tree) {
                    if (!seen.contains(node.val)) {
                        root = node;
                        break;
                    }
                }
                return root;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1506, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1506,\"name\":\"findRoot\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,null,3,2,4,null,5,6]],\"expected\":[1,null,3,2,4,null,5,6]},{\"inputs\":[[1,null,2,3,4,5,null,null,6,7,null,8,null,9,10,null,null,11,null,12,null,13,null,null,14]],\"expected\":[1,null,2,3,4,5,null,null,6,7,null,8,null,9,10,null,null,11,null,12,null,13,null,null,14]}]}";
}
