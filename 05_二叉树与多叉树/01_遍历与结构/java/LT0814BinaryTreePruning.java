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
 * LeetCode 814 · 二叉树剪枝 / Binary Tree Pruning · Medium
 * 配套笔记  ../LT_0814_二叉树与多叉树_二叉树剪枝.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,null,0,0,1]] → [1,null,0,null,1]
 * 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #957
 * https://leetcode.cn/problems/binary-tree-pruning/
 * 递归
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0814.Binary%20Tree%20Pruning/README.md
 */
public class LT0814BinaryTreePruning {
    /**
     * 解法 1 · 递归
     * 需要删去所有不含 $1$ 的子树。自顶向下无法在见到子树之前判断，应先递归处理左右孩子，再根据子树是否已被清空决定当前结点是否保留。 后序返回后，若结点值为 $0$ 且左右皆空，则整棵子树可删。结点至多 $200$ 个，一次 DFS 即可。 我们首先判断当前节点是否为空，如果为空则直接返回空节点。 否则，我们递归地对左右子树进行剪枝，并将剪枝后的左右子树重新赋值给当前节点的左右子节点。然后判断当前节点的值是否为 0 且左右子节点都为空，如果是则返回空节点，否则返回当前节点。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉树的节点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0814.Binary%20Tree%20Pruning/README.md
     */
    public static class Method1 {
        public static class Solution {
            public TreeNode pruneTree(TreeNode root) {
                // 需要删去所有不含 1 的子树。自顶向下无法在见到子树之前判断，应先递归处理左右孩子，再根据子树是否已被清空决定当前结点是否保留。 后序返回后，若结点值为 0 且左右皆空，则整棵子树可删。结点至多 200 个，一次 DFS 即可。
                if (root == null) {
                    return null;
                }
                root.left = pruneTree(root.left);
                root.right = pruneTree(root.right);
                if (root.val == 0 && root.left == null && root.right == null) {
                    return null;
                }
                return root;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(814, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":814,\"name\":\"pruneTree\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,null,0,0,1]],\"expected\":[1,null,0,null,1]},{\"inputs\":[[1,0,1,0,0,0,1]],\"expected\":[1,null,1,null,1]},{\"inputs\":[[1,1,0,1,1,0,1,0]],\"expected\":[1,1,0,1,1,null,1]}]}";
}
