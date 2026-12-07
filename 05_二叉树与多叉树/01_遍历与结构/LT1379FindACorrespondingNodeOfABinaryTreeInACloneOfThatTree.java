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
 * LeetCode 1379 · 找出克隆二叉树中的相同节点 / Find a Corresponding Node of a Binary Tree in a Clone of That Tree · Easy
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1462
 * https://leetcode.cn/problems/find-a-corresponding-node-of-a-binary-tree-in-a-clone-of-that-tree/
 * DFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1379.Find%20a%20Corresponding%20Node%20of%20a%20Binary%20Tree%20in%20a%20Clone%20of%20That%20Tree/README.md
 */
public class LT1379FindACorrespondingNodeOfABinaryTreeInACloneOfThatTree {
    /**
     * 解法 1 · DFS
     * 在结构相同的克隆树上找到与 $target$ 对应的节点。节点值可以用来对照，但进阶允许重复值，故不能只比数值。两棵树同步 DFS，在原树走到 $target$ 时返回克隆树上的同位节点。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是树中节点的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1379.Find%20a%20Corresponding%20Node%20of%20a%20Binary%20Tree%20in%20a%20Clone%20of%20That%20Tree/README.md
     */
    public static class Method1 {
        /**
         * Definition for a binary tree node.
         * public class TreeNode {
         *     int val;
         *     TreeNode left;
         *     TreeNode right;
         *     TreeNode(int x) { val = x; }
         * }
         */

        public static class Solution {
            private TreeNode target;

            public final TreeNode getTargetCopy(
                final TreeNode original, final TreeNode cloned, final TreeNode target) {
                this.target = target;
                return dfs(original, cloned);
            }

            private TreeNode dfs(TreeNode root1, TreeNode root2) {
                if (root1 == null) {
                    return null;
                }
                if (root1 == target) {
                    return root2;
                }
                TreeNode res = dfs(root1.left, root2.left);
                return res == null ? dfs(root1.right, root2.right) : res;
            }
        }
    }


    /**
     * 解法 2 · 逐项维护状态
     * 完整实现位于本题的 Java 文件。返回处 `return getTargetCopy(original.right, cloned.right, target)` 给出了这一版最终取值的位置。
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1301_1400/s1379_find_a_corresponding_node_of_a_binary_tree_in_a_clone_of_that_tree/Solution.java
     */
    public static class Method2 {
        /*
         * Definition for a binary tree node.
         * public class TreeNode {
         *     int val;
         *     TreeNode left;
         *     TreeNode right;
         *     TreeNode(int x) { val = x; }
         * }
         */
        public static class Solution {
            public final TreeNode getTargetCopy(
                    final TreeNode original, final TreeNode cloned, final TreeNode target) {
                if (original == null) {
                    return null;
                }
                if (original.val == target.val) {
                    return cloned;
                }
                TreeNode left = getTargetCopy(original.left, cloned.left, target);
                if (left != null && left.val == target.val) {
                    return left;
                }
                return getTargetCopy(original.right, cloned.right, target);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1379, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1379,\"name\":\"getTargetCopy\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[7,4,3,null,null,6,19],3],\"expected\":3},{\"inputs\":[[7],7],\"expected\":7},{\"inputs\":[[8,null,6,null,5,null,4,null,3,null,2,null,1],4],\"expected\":4}]}";
}
