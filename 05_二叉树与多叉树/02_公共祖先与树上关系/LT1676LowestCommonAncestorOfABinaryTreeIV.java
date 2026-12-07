package com.shinnlove.springall.algorithm.leetcode.tree_05.ancestor;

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
 * LeetCode 1676 · 二叉树的最近公共祖先 IV / Lowest Common Ancestor of a Binary Tree IV · Medium
 * 05_二叉树与多叉树 / 02_公共祖先与树上关系 · 全局 #885
 * https://leetcode.cn/problems/lowest-common-ancestor-of-a-binary-tree-iv/
 * 哈希表 + DFS、哈希集合
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1676.Lowest%20Common%20Ancestor%20of%20a%20Binary%20Tree%20IV/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1676.%20Lowest%20Common%20Ancestor%20of%20a%20Binary%20Tree%20IV
 */
public class LT1676LowestCommonAncestorOfABinaryTreeIV {
    /**
     * 解法 1 · 哈希表 + DFS
     * 求一组结点的 LCA，结点保证都在树中。把目标放进集合后，标准树 LCA 递归仍然成立：子树返回命中的目标或已算出的祖先。 当前结点本身是目标则直接返回；左右都非空则当前为祖先，否则传递非空一侧。 我们用一个哈希表 $s$ 记录数组 $nodes$ 中所有节点的值，然后使用深度优先搜索，当遍历到的节点为空或者节点的值在哈希表 $s$ 中时，返回当前节点。否则，递归遍历左右子树，如果左右子树的返回值都不为空，说明当前节点就是最近公共祖先，否则返回不为空的那个子树的返回值。
     * 时间复杂度 O(n + m)，空间复杂度 O(n + m)。其中 n 和 m 分别是二叉树的节点数和数组 nodes 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1676.Lowest%20Common%20Ancestor%20of%20a%20Binary%20Tree%20IV/README.md
     */
    public static class Method1 {
        public static class Solution {
            private Set<Integer> s = new HashSet<>();

            public TreeNode lowestCommonAncestor(TreeNode root, TreeNode[] nodes) {
                // 求一组结点的 LCA，结点保证都在树中。把目标放进集合后，标准树 LCA 递归仍然成立：子树返回命中的目标或已算出的祖先。 当前结点本身是目标则直接返回；左右都非空则当前为祖先，否则传递非空一侧。
                for (TreeNode node : nodes) {
                    s.add(node.val);
                }
                return dfs(root);
            }

            private TreeNode dfs(TreeNode root) {
                if (root == null || s.contains(root.val)) {
                    return root;
                }
                TreeNode left = dfs(root.left);
                TreeNode right = dfs(root.right);
                if (left == null) {
                    return right;
                }
                if (right == null) {
                    return left;
                }
                return root;
            }
        }
    }

    /**
     * 解法 2 · 哈希集合
     * 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1676.%20Lowest%20Common%20Ancestor%20of%20a%20Binary%20Tree%20IV
     */
    public static class Method2 {
        public static class Solution {
          public TreeNode lowestCommonAncestor(TreeNode root, TreeNode[] nodes) {
            Set<TreeNode> nodesSet = new HashSet<>(Arrays.asList(nodes));
            return lca(root, nodesSet);
          }

          private TreeNode lca(TreeNode root, Set<TreeNode> nodesSet) {
            if (root == null)
              return null;
            if (nodesSet.contains(root))
              return root;
            TreeNode left = lca(root.left, nodesSet);
            TreeNode right = lca(root.right, nodesSet);
            if (left != null && right != null)
              return root;
            return left == null ? right : left;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1676, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1676,\"name\":\"lowestCommonAncestor\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,5,1,6,2,0,8,null,null,7,4],[4,7]],\"expected\":2},{\"inputs\":[[3,5,1,6,2,0,8,null,null,7,4],[1]],\"expected\":1},{\"inputs\":[[3,5,1,6,2,0,8,null,null,7,4],[7,6,2,4]],\"expected\":5},{\"inputs\":[[3,5,1,6,2,0,8,null,null,7,4],[0,1,2,3,4,5,6,7,8]],\"expected\":3}]}";
}
