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
 * LeetCode 545 · 二叉树的边界 / Boundary of Binary Tree · Medium
 * 配套笔记  ../LT_0545_二叉树与多叉树_二叉树的边界.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,null,2,3,4]] → [1,3,4,2]
 * 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #535
 * https://leetcode.cn/problems/boundary-of-binary-tree/
 * DFS、Simple Solution、Using PreOrder Traversal
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0545.Boundary%20of%20Binary%20Tree/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/boundary-of-binary-tree.md
 */
public class LT0545BoundaryOfBinaryTree {
    /**
     * 解法 1 · DFS
     * 边界由逆时针的左边界、底端叶子、右边界组成，根只计一次，叶子不与左右边界重复。一次遍历难以同时满足三种方向与去重。 分三次 DFS：左链优先走左（无左走右）且不含叶子；叶子单独收集；右链优先走右且事后反转。根若不是叶子则先放入答案，再拼接三段。三种角色用参数 $i$ 区分。 首先，如果树只有一个节点，那么直接返回这个节点的值的列表。 否则，我们可以通过深度优先搜索，找到二叉树的左边界、叶节点和右边界。 具体地，我们可以通过一个递归函数 $dfs$ 来找到这三个部分。在 $dfs$ 函数中，我们需要传入一个列表 $nums$，一个节点 $root$ 和一个整数 $i$，其中 $nums$ 用来存储当前部分的节点值，而 $root$ 和 $i$ 分别表示当前节点和当前部分的类型（左边界, 叶节点或右边界）。 函数的具体实现如下： - 如果 $root$ 为空，那么直接返回。 - 如果 $i = 0$，那么我们需要找到左边界。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0545.Boundary%20of%20Binary%20Tree/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<Integer> boundaryOfBinaryTree(TreeNode root) {
                // 边界由逆时针的左边界、底端叶子、右边界组成，根只计一次，叶子不与左右边界重复。一次遍历难以同时满足三种方向与去重。 分三次 DFS：左链优先走左（无左走右）且不含叶子；叶子单独收集；右链优先走右且事后反转。根若不是叶子则先放入答案，再拼接三段。三种角色用参数 i 区分。
                List<Integer> ans = new ArrayList<>();
                ans.add(root.val);
                if (root.left == root.right) {
                    return ans;
                }
                List<Integer> left = new ArrayList<>();
                List<Integer> leaves = new ArrayList<>();
                List<Integer> right = new ArrayList<>();
                // 1. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                dfs(left, root.left, 0);
                dfs(leaves, root, 1);
                // 2. 跟踪右子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                dfs(right, root.right, 2);

                ans.addAll(left);
                ans.addAll(leaves);
                Collections.reverse(right);
                ans.addAll(right);
                return ans;
            }

            private void dfs(List<Integer> nums, TreeNode root, int i) {
                // 3. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return;
                }
                if (i == 0) {
                    if (root.left != root.right) {
                        nums.add(root.val);
                        if (root.left != null) {
                            dfs(nums, root.left, i);
                        } else {
                            dfs(nums, root.right, i);
                        }
                    }
                } else if (i == 1) {
                    if (root.left == root.right) {
                        // 4. 样例 1 中，观察本行执行后 nums 的变化（节选）  [3] → [3,4]。
                        nums.add(root.val);
                    } else {
                        dfs(nums, root.left, i);
                        dfs(nums, root.right, i);
                    }
                } else {
                    if (root.left != root.right) {
                        nums.add(root.val);
                        if (root.right != null) {
                            dfs(nums, root.right, i);
                        } else {
                            dfs(nums, root.left, i);
                        }
                    }
                }
            }
        }
    }

    /**
     * 解法 2 · Simple Solution
     * The boundary of a binary tree consists of three parts traversed in order: the left boundary (top to bottom, excluding leaves), all leaf nodes (left to right), and the right boundary (bottom to top, excluding leaves). We handle each part separately: traverse down the left edge, collect all leaves via recursion, and traverse down the right edge while using a stack to reverse the order.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/boundary-of-binary-tree.md
     */
    public static class Method2 {
        public static class Solution {
            public boolean isLeaf(TreeNode t) {
                return t.left == null && t.right == null;
            }

            public void addLeaves(List<Integer> res, TreeNode root) {
                if (isLeaf(root)) {
                    // 1. 样例 1 中，观察本行执行后 res 的变化（节选）  [1,3] → [1,3,4]。
                    res.add(root.val);
                } else {
                    if (root.left != null) {
                        addLeaves(res, root.left);
                    }
                    if (root.right != null) {
                        addLeaves(res, root.right);
                    }
                }
            }

            public List<Integer> boundaryOfBinaryTree(TreeNode root) {
                ArrayList<Integer> res = new ArrayList<>();

                // 2. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return res;
                }

                if (!isLeaf(root)) {
                    res.add(root.val);
                }

                TreeNode t = root.left;
                while (t != null) {
                    if (!isLeaf(t)) {
                        res.add(t.val);
                    }
                    if (t.left != null) {
                        t = t.left;
                    } else {
                        t = t.right;
                    }

                }

                addLeaves(res, root);

                Stack<Integer> s = new Stack<>();
                t = root.right;
                while (t != null) {
                    if (!isLeaf(t)) {
                        s.push(t.val);
                    }
                    if (t.right != null) {
                        t = t.right;
                    } else {
                        t = t.left;
                    }
                }
                while (!s.empty()) {
                    res.add(s.pop());
                }
                return res;
            }
        }
    }

    /**
     * 解法 3 · Using PreOrder Traversal
     * We can collect all boundary nodes in a single preorder traversal by tracking where each node belongs. Using a flag system, we mark nodes as: root (`0`), left boundary (`1`), right boundary (`2`), or internal (`3`). During traversal, we determine each child's flag based on the parent's flag and whether siblings exist. Left boundary nodes go directly to the result, right boundary nodes are collected in reverse order, and leav…
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/boundary-of-binary-tree.md
     */
    public static class Method3 {
        public static class Solution {
            public List < Integer > boundaryOfBinaryTree(TreeNode root) {
                List < Integer > left_boundary = new LinkedList < > (), right_boundary = new LinkedList < > (), leaves = new LinkedList < > ();
                preorder(root, left_boundary, right_boundary, leaves, 0);
                left_boundary.addAll(leaves);
                left_boundary.addAll(right_boundary);
                return left_boundary;
            }

            public boolean isLeaf(TreeNode cur) {
                return (cur.left == null && cur.right == null);
            }

            public boolean isRightBoundary(int flag) {
                return (flag == 2);
            }

            public boolean isLeftBoundary(int flag) {
                return (flag == 1);
            }

            public boolean isRoot(int flag) {
                return (flag == 0);
            }

            public int leftChildFlag(TreeNode cur, int flag) {
                if (isLeftBoundary(flag) || isRoot(flag))
                    return 1;
                else if (isRightBoundary(flag) && cur.right == null)
                    return 2;
                else return 3;
            }

            public int rightChildFlag(TreeNode cur, int flag) {
                if (isRightBoundary(flag) || isRoot(flag))
                    return 2;
                else if (isLeftBoundary(flag) && cur.left == null)
                    return 1;
                else return 3;
            }

            public void preorder(TreeNode cur, List < Integer > left_boundary, List < Integer > right_boundary, List < Integer > leaves, int flag) {
                // 处理 cur 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (cur == null)
                    return;

                if (isRightBoundary(flag))
                    right_boundary.add(0, cur.val);
                else if (isLeftBoundary(flag) || isRoot(flag))
                    left_boundary.add(cur.val);
                else if (isLeaf(cur))
                    leaves.add(cur.val);

                preorder(cur.left, left_boundary, right_boundary, leaves, leftChildFlag(cur, flag));
                preorder(cur.right, left_boundary, right_boundary, leaves, rightChildFlag(cur, flag));
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(545, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":545,\"name\":\"boundaryOfBinaryTree\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,null,2,3,4]],\"expected\":[1,3,4,2]},{\"inputs\":[[1,2,3,4,5,6,null,null,null,7,8,9,10]],\"expected\":[1,2,4,7,8,9,10,6,3]}]}";
}
