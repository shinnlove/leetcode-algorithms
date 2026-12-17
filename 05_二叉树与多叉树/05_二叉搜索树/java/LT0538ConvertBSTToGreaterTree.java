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
 * LeetCode 538 · 把二叉搜索树转换为累加树 / Convert BST to Greater Tree · Medium
 * 配套笔记  ../LT_0538_二叉树与多叉树_把二叉搜索树转换为累加树.md
 * 手算样例 2（参数列表 → 参考结果）  [[0,null,1]] → [1,null,1]
 * 自测  仅比较父子值可能漏掉祖先的限制。检查左、右子树中更深的节点是否也满足对应的范围。
 * 05_二叉树与多叉树 / 05_二叉搜索树 · 全局 #693
 * https://leetcode.cn/problems/convert-bst-to-greater-tree/
 * 递归、Morris 遍历、显式栈
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0538.Convert%20BST%20to%20Greater%20Tree/README.md
 */
public class LT0538ConvertBSTToGreaterTree {
    /**
     * 解法 1 · 递归
     * 把每个节点改成「不小于它的所有值之和」。BST 中这些值正好是反中序（右-根-左）已经走过的节点。 反中序累加到 $s$，再写回当前节点。右子树先于左子树处理，保证用到的都是更大的键。一次遍历完成。 按照“右根左”的顺序，递归遍历二叉搜索树，累加遍历到的所有节点值到 $s$ 中，然后每次赋值给对应的 `node` 节点。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉搜索树的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0538.Convert%20BST%20to%20Greater%20Tree/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int s;

            public TreeNode convertBST(TreeNode root) {
                // 把每个节点改成「不小于它的所有值之和」。BST 中这些值正好是反中序（右-根-左）已经走过的节点。 反中序累加到 s，再写回当前节点。右子树先于左子树处理，保证用到的都是更大的键。一次遍历完成。
                dfs(root);
                return root;
            }

            private void dfs(TreeNode root) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return;
                }
                // 2. 跟踪右子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                dfs(root.right);
                s += root.val;
                root.val = s;
                // 3. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                dfs(root.left);
            }
        }
    }

    /**
     * 解法 2 · Morris 遍历
     * 递归反中序需要 $O(h)$ 栈。Morris 用右子树的最左空指针暂存后继，把递归栈省掉。 向右走时穿线，回到节点时累加并写回，再拆线向左。访问顺序仍是右-根-左，语义与方法一相同，额外空间为常数。 定义 s 表示二叉搜索树节点值累加和。遍历二叉树节点： 1. 若当前节点 root 的右子树为空，将当前节点值添加至 s 中，更新当前节点值为 s，并将当前节点更新为 `root.left`。 2. 若当前节点 root 的右子树不为空，找到右子树的最左节点 next（也即是 root 节点在中序遍历下的后继节点）： - 若后继节点 next 的左子树为空，将后继节点的左子树指向当前节点 root，并将当前节点更新为 `root.right`。 - 若后继节点 next 的左子树不为空，将当前节点值添加 s 中，更新当前节点值为 s，然后将后继节点左子树指向空（即解除 next 与 root 的指向关系），并将当前节点更新为 `root.left`。
     * Morris 遍历无需使用栈，时间复杂度 O(n)，空间复杂度为 O(1)。核心思想是：
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0538.Convert%20BST%20to%20Greater%20Tree/README.md
     */
    public static class Method2 {
        public static class Solution {
            public TreeNode convertBST(TreeNode root) {
                // 递归反中序需要 O(h) 栈。Morris 用右子树的最左空指针暂存后继，把递归栈省掉。 向右走时穿线，回到节点时累加并写回，再拆线向左。访问顺序仍是右-根-左，语义与方法一相同，额外空间为常数。
                int s = 0;
                TreeNode node = root;
                while (root != null) {
                    if (root.right == null) {
                        // 1. 本轮对 s 的贡献是 root.val。手推时保留累加前后的两个值，检查是否多算了一次。
                        s += root.val;
                        root.val = s;
                        root = root.left;
                    } else {
                        // 2. 样例 1 中，观察本行执行后 next 的变化（节选）  树节点(6) → 树节点(7) → 树节点(8) → 树节点(8)。
                        TreeNode next = root.right;
                        while (next.left != null && next.left != root) {
                            next = next.left;
                        }
                        if (next.left == null) {
                            next.left = root;
                            root = root.right;
                        } else {
                            s += root.val;
                            root.val = s;
                            next.left = null;
                            root = root.left;
                        }
                    }
                }
                return node;
            }
        }
    }

    /**
     * 解法 3 · 显式栈
     * 把每个结点改成不小于它的所有值之和。二叉搜索树里这些值正好是反中序（右、根、左）已经走过的结点。先递归走右子树再写回，在较短的树上是对的。 结点个数可达 $10^4$。右链使这次遍历按结点个数递归，调用栈会溢出。 累加和只依赖已经访问过的更大的键，每个结点不需要子树的返回值，只要先处理右孩子、再改自己、再处理左孩子。 因此用显式栈做反中序。进入结点时压入退出标记和右孩子；退出时把当前值累加进 $s$ 并写回，再压入左孩子。 我们用显式栈按“右、根、左”的顺序遍历二叉搜索树。进入结点时压入退出标记和右孩子；退出时把结点值累加到 $s$，再把 $s$ 写回该结点，然后压入左孩子。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉搜索树的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0538.Convert%20BST%20to%20Greater%20Tree/README.md
     */
    public static class Method3 {
        public static class Solution {
            private static class Frame {
                TreeNode node;
                int state;

                Frame(TreeNode node, int state) {
                    this.node = node;
                    this.state = state;
                }
            }

            public TreeNode convertBST(TreeNode root) {
                // 把每个结点改成不小于它的所有值之和。二叉搜索树里这些值正好是反中序（右、根、左）已经走过的结点。先递归走右子树再写回，在较短的树上是对的。 结点个数可达 10^4。右链使这次遍历按结点个数递归，调用栈会溢出。 累加和只依赖已经访问过的更大的键，每个结点不需要子树的返回值，只要先处理右孩子、再改自己、再处理左孩子。 因此用显式栈做反中序。进入结点时压入退出标记和右孩子；退出时把当前值累加进 s 并写回，再压入左孩子。
                int s = 0;
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return null;
                }
                Deque<Frame> stk = new ArrayDeque<>();
                stk.push(new Frame(root, 0));
                while (!stk.isEmpty()) {
                    Frame cur = stk.pop();
                    // 2. 样例 1 中，观察本行执行后 node 的变化（节选）  树节点(4) → 树节点(6) → 树节点(7) → 树节点(8)。
                    TreeNode node = cur.node;
                    if (cur.state == 0) {
                        stk.push(new Frame(node, 1));
                        if (node.right != null) {
                            stk.push(new Frame(node.right, 0));
                        }
                        continue;
                    }
                    // 3. 本轮对 s 的贡献是 node.val。手推时保留累加前后的两个值，检查是否多算了一次。
                    s += node.val;
                    node.val = s;
                    if (node.left != null) {
                        stk.push(new Frame(node.left, 0));
                    }
                }
                return root;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(538, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":538,\"name\":\"convertBST\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[4,1,6,0,2,5,7,null,null,null,3,null,null,null,8]],\"expected\":[30,36,21,36,35,26,15,null,null,null,33,null,null,null,8]},{\"inputs\":[[0,null,1]],\"expected\":[1,null,1]}]}";
}
