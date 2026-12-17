package com.shinnlove.springall.algorithm.leetcode.tree_05.bst;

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
 * LeetCode 700 · 二叉搜索树中的搜索 / Search in a Binary Search Tree · Easy
 * 配套笔记  ../LT_0700_二叉树与多叉树_二叉搜索树中的搜索.md
 * 用大小关系只走一侧。
 * 手算样例 1（参数列表 → 参考结果）  [[4,2,7,1,3],2] → [2,1,3]
 * 自测  仅比较父子值可能漏掉祖先的限制。检查左、右子树中更深的节点是否也满足对应的范围。
 * 05_二叉树与多叉树 / 05_二叉搜索树 · 全局 #210
 * https://leetcode.cn/problems/search-in-a-binary-search-tree/
 * 递归
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0700.Search%20in%20a%20Binary%20Search%20Tree/README.md
 */
public class LT0700SearchInABinarySearchTree {
    /**
     * 解法 1 · 递归
     * 题目要求返回值为 $val$ 的节点及其整棵子树。节点数不超过 $5000$，整树扫描在时间上可以接受，但会丢掉二叉搜索树「左小右大」这一结构。 若当前节点值已经等于目标，答案就是它本身；若更大，目标只可能在左子树，反之只可能在右子树。因此每次比较后只需进入一侧，不必同时展开两棵子树。 递归自然对应这一过程：空节点或命中则返回当前节点，否则按大小关系进入左或右。最坏仍可能走到一条链，时间与栈空间均为 $O(n)$。 我们判断当前节点是否为空或者当前节点的值是否等于目标值，如果是则返回当前节点。 否则，如果当前节点的值大于目标值，则递归搜索左子树，否则递归搜索右子树。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0700.Search%20in%20a%20Binary%20Search%20Tree/README.md
     */
    public static class Method1 {
        public static class Solution {
            public TreeNode searchBST(TreeNode root, int val) {
                // 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null || root.val == val) {
                    return root;
                }
                return root.val > val ? searchBST(root.left, val) : searchBST(root.right, val);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(700, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":700,\"name\":\"searchBST\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[4,2,7,1,3],2],\"expected\":[2,1,3]},{\"inputs\":[[4,2,7,1,3],5],\"expected\":[]}]}";
}
