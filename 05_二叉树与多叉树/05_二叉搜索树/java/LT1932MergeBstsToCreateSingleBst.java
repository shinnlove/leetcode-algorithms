package com.shinnlove.springall.algorithm.leetcode.tree_05.bst;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.List;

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
 * LeetCode 1932 · 合并多棵二叉搜索树 / Merge BSTs to Create Single BST · Hard
 * 配套笔记  ../LT_1932_二叉树与多叉树_合并多棵二叉搜索树.md
 * 手算样例 1（参数列表 → 参考结果）  [[[2,1],[3,2,5],[5,4]]] → [3,2,5,1,null,4]
 * 自测  仅比较父子值可能漏掉祖先的限制。检查左、右子树中更深的节点是否也满足对应的范围。
 * 05_二叉树与多叉树 / 05_二叉搜索树 · 全局 #1636
 * https://leetcode.cn/problems/merge-bsts-to-create-single-bst/
 * 哈希计数
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1932.%20Merge%20BSTs%20to%20Create%20Single%20BST
 */
public class LT1932MergeBstsToCreateSingleBst {
    /**
     * 解法 1 · 哈希计数
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1932.%20Merge%20BSTs%20to%20Create%20Single%20BST
     */
    public static class Method1 {
        public static class Solution {
          public TreeNode canMerge(List<TreeNode> trees) {
            Map<Integer, TreeNode> valToNode = new HashMap<>(); // {val: node}
            Map<Integer, Integer> count = new HashMap<>();      // {val: freq}

            for (TreeNode tree : trees) {
              valToNode.put(tree.val, tree);
              // 1. count 用 tree.val 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
              count.merge(tree.val, 1, Integer::sum);
              if (tree.left != null)
                // 2. count 用 tree.left.val 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                count.merge(tree.left.val, 1, Integer::sum);
              if (tree.right != null)
                // 3. count 用 tree.right.val 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                count.merge(tree.right.val, 1, Integer::sum);
            }

            for (TreeNode tree : trees)
              if (count.get(tree.val) == 1) {
                if (isValidBST(tree, null, null, valToNode) && valToNode.size() <= 1)
                  return tree;
                return null;
              }

            return null;
          }

          private boolean isValidBST(TreeNode tree, TreeNode minNode, TreeNode maxNode,
                                     Map<Integer, TreeNode> valToNode) {
            if (tree == null)
              return true;
            if (minNode != null && tree.val <= minNode.val)
              return false;
            if (maxNode != null && tree.val >= maxNode.val)
              return false;
            if (tree.left == null && tree.right == null && valToNode.containsKey(tree.val)) {
              final int val = tree.val;
              tree.left = valToNode.get(val).left;
              tree.right = valToNode.get(val).right;
              // 4. 样例 1 中，观察本行执行后 valToNode 的变化（节选）  {3:树节点(3),5:树节点(5)} → {3:树节点(3)}。
              valToNode.remove(val);
            }

            return                                                 //
                isValidBST(tree.left, minNode, tree, valToNode) && //
                isValidBST(tree.right, tree, maxNode, valToNode);
          }
        }
    }


    /**
     * 解法 2 · 哈希表、层次、队列
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1901_2000/s1932_merge_bsts_to_create_single_bst/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            private static final Map<Integer, TreeNode> ROOT_VALS = new HashMap<>();

            public TreeNode canMerge(List<TreeNode> trees) {
                TreeNode root = findRoot(trees);
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return null;
                }

                for (TreeNode t : trees) {
                    // 2. 样例 1 中，观察本行执行后 ROOT_VALS 的变化（节选）  {2:树节点(2)} → {2:树节点(2),3:树节点(3)} → {2:树节点(2),3:树节点(3),5:树节点(5)}。
                    ROOT_VALS.put(t.val, t);
                }

                bfs(root);

                if (!isValidBST(root) || ROOT_VALS.size() != 1) {
                    return null;
                }

                return root;
            }

            private TreeNode findRoot(List<TreeNode> trees) {
                TreeNode root = null;
                Map<Integer, Integer> valCnts = new HashMap<>();
                for (TreeNode t : trees) {
                    // 3. 查 valCnts 时，键 t.val 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    valCnts.put(t.val, valCnts.getOrDefault(t.val, 0) + 1);
                    if (t.left != null) {
                        // 4. 查 valCnts 时，键 t.left.val 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                        valCnts.put(t.left.val, valCnts.getOrDefault(t.left.val, 0) + 1);
                    }
                    if (t.right != null) {
                        valCnts.put(t.right.val, valCnts.getOrDefault(t.right.val, 0) + 1);
                    }
                }

                for (TreeNode t : trees) {
                    if (valCnts.get(t.val) == 1) {
                        if (root == null) {
                            root = t;
                        } else {
                            return null;
                        }
                    }
                }

                return root;
            }

            private void bfs(TreeNode root) {
                Queue<TreeNode> q = new ArrayDeque<>();
                q.offer(root);

                while (!q.isEmpty()) {
                    int size = q.size();
                    for (int i = 0; i < size; i++) {
                        TreeNode parent = q.poll();
                        if (parent.left != null && ROOT_VALS.containsKey(parent.left.val)) {
                            TreeNode toConnect = ROOT_VALS.get(parent.left.val);
                            ROOT_VALS.remove(toConnect.val);
                            parent.left = toConnect;
                            q.offer(parent.left);
                        }
                        if (parent.right != null && ROOT_VALS.containsKey(parent.right.val)) {
                            TreeNode toConnect = ROOT_VALS.get(parent.right.val);
                            ROOT_VALS.remove(toConnect.val);
                            parent.right = toConnect;
                            q.offer(parent.right);
                        }
                    }
                }
            }

            private boolean isValidBST(TreeNode root) {
                return isValidBST(root, Integer.MIN_VALUE, Integer.MAX_VALUE);
            }

            private boolean isValidBST(TreeNode root, int min, int max) {
                if (root == null) {
                    return true;
                }
                if (root.val <= min || root.val >= max) {
                    return false;
                }

                return isValidBST(root.left, min, root.val) && isValidBST(root.right, root.val, max);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1932, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1932,\"name\":\"canMerge\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[2,1],[3,2,5],[5,4]]],\"expected\":[3,2,5,1,null,4]},{\"inputs\":[[[5,3,8],[3,2,6]]],\"expected\":[]},{\"inputs\":[[[5,4],[3]]],\"expected\":[]}]}";
}
