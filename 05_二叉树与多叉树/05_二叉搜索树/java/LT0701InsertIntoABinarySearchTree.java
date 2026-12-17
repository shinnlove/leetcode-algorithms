package com.shinnlove.springall.algorithm.leetcode.tree_05.bst;
import java.util.List;
import java.util.ArrayList;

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
 * LeetCode 701 · 二叉搜索树中的插入操作 / Insert into a Binary Search Tree · Medium
 * 配套笔记  ../LT_0701_二叉树与多叉树_二叉搜索树中的插入操作.md
 * 沿搜索路径插入。
 * 手算样例 1（参数列表 → 参考结果）  [[4,2,7,1,3],5] → [4,2,7,1,3,5]
 * 自测  仅比较父子值可能漏掉祖先的限制。检查左、右子树中更深的节点是否也满足对应的范围。
 * 05_二叉树与多叉树 / 05_二叉搜索树 · 全局 #456
 * https://leetcode.cn/problems/insert-into-a-binary-search-tree/
 * 递归
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0701.Insert%20into%20a%20Binary%20Search%20Tree/README.md
 */
public class LT0701InsertIntoABinarySearchTree {
    /**
     * 解法 1 · 递归
     * 需要在二叉搜索树中插入一个尚未出现的值，并返回新的根。节点数不超过 $10^4$，任意正确的插入路径都可以通过。 插入位置由 BST 的有序性唯一确定：沿比较路径走到空位，在该处挂上新节点即可，无需旋转或重构。空树则新节点自身即为根。 因此按当前值与 $val$ 的大小递归进入左或右子树，并把返回的子树根接回当前节点。最坏沿一条链下降，时间与栈空间均为 $O(n)$。 如果根节点为空，我们直接创建一个新节点，值为 $val$，并返回。 如果根节点的值大于 $val$，我们递归地将 $val$ 插入到左子树中，并将左子树的根节点更新为返回后的根节点。 如果根节点的值小于 $val$，我们递归地将 $val$ 插入到右子树中，并将右子树的根节点更新为返回后的根节点。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0701.Insert%20into%20a%20Binary%20Search%20Tree/README.md
     */
    public static class Method1 {
        public static class Solution {
            public TreeNode insertIntoBST(TreeNode root, int val) {
                // 需要在二叉搜索树中插入一个尚未出现的值，并返回新的根。节点数不超过 10^4，任意正确的插入路径都可以通过。 插入位置由 BST 的有序性唯一确定：沿比较路径走到空位，在该处挂上新节点即可，无需旋转或重构。空树则新节点自身即为根。 因此按当前值与 val 的大小递归进入左或右子树，并把返回的子树根接回当前节点。最坏沿一条链下降，时间与栈空间均为 O(n)。
                if (root == null) {
                    return new TreeNode(val);
                }
                if (root.val > val) {
                    root.left = insertIntoBST(root.left, val);
                } else {
                    root.right = insertIntoBST(root.right, val);
                }
                return root;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(701, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":701,\"name\":\"insertIntoBST\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[4,2,7,1,3],5],\"expected\":[4,2,7,1,3,5]},{\"inputs\":[[40,20,60,10,30,50,70],25],\"expected\":[40,20,60,10,30,50,70,null,null,25]},{\"inputs\":[[4,2,7,1,3,null,null,null,null,null,null],5],\"expected\":[4,2,7,1,3,5]}]}";
}
