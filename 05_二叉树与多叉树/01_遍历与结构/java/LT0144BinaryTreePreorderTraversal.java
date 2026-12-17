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
 * LeetCode 144 · 二叉树的前序遍历 / Binary Tree Preorder Traversal · Easy
 * 配套笔记  ../LT_0144_二叉树与多叉树_二叉树的前序遍历.md
 * 前序为根左右，可用栈模拟递归。
 * 手算样例 1（参数列表 → 参考结果）  [[1,null,2,3]] → [1,2,3]
 * 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #312
 * https://leetcode.cn/problems/binary-tree-preorder-traversal/
 * 递归遍历、栈实现非递归遍历、Morris 实现前序遍历
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0144.Binary%20Tree%20Preorder%20Traversal/README.md
 */
public class LT0144BinaryTreePreorderTraversal {
    /**
     * 解法 1 · 递归遍历
     * 前序是「根、左、右」。树按递归定义，先记录根再递归左右即可。 $n≤ 100$，递归栈可以接受。进阶才要求改成迭代。 我们先访问根节点，然后递归左子树和右子树。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点数，空间复杂度主要取决于递归调用的栈空间。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0144.Binary%20Tree%20Preorder%20Traversal/README.md
     */
    public static class Method1 {
        public static class Solution {
            private List<Integer> ans = new ArrayList<>();

            public List<Integer> preorderTraversal(TreeNode root) {
                dfs(root);
                return ans;
            }

            private void dfs(TreeNode root) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return;
                }
                ans.add(root.val);
                // 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                dfs(root.left);
                dfs(root.right);
            }
        }
    }

    /**
     * 解法 2 · 栈实现非递归遍历
     * 方法一已经得到正确序列，进阶要去掉系统递归。显式栈先压右再压左，弹出时先处理根，顺序与前序相同，空间仍为 $O(n)$。 栈实现非递归遍历的思路如下： 1. 定义一个栈 $stk$，先将根节点压入栈 1. 若栈不为空，每次从栈中弹出一个节点 1. 处理该节点 1. 先把节点右孩子压入栈，接着把节点左孩子压入栈（如果有孩子节点） 1. 重复 2-4 1. 返回结果
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点数，空间复杂度主要取决于栈空间。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0144.Binary%20Tree%20Preorder%20Traversal/README.md
     */
    public static class Method2 {
        public static class Solution {
            public List<Integer> preorderTraversal(TreeNode root) {
                List<Integer> ans = new ArrayList<>();
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return ans;
                }
                Deque<TreeNode> stk = new ArrayDeque<>();
                stk.push(root);
                while (!stk.isEmpty()) {
                    // 2. 样例 1 中，观察本行执行后 node 的变化（节选）  树节点(1) → 树节点(2) → 树节点(3)。
                    TreeNode node = stk.pop();
                    ans.add(node.val);
                    if (node.right != null) {
                        stk.push(node.right);
                    }
                    if (node.left != null) {
                        stk.push(node.left);
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 3 · Morris 实现前序遍历
     * 方法二仍把空间留在 $O(h)$。Morris 把左子树最右空指针临时接到当前根，沿左链走下去，第一次到达时输出根，回来再拆掉。树自身的空指针充当栈，空间 $O(1)$。 遍历二叉树节点， 1. 若当前节点 `root` 的左子树为空，将当前节点值添加至结果列表 $ans$ 中，并将当前节点更新为 `root.right` 1. 若当前节点 `root` 的左子树不为空，找到左子树的最右节点 `pre`（也即是 `root` 节点在中序遍历下的前驱节点）： - 若前驱节点 `pre` 的右子树为空，将当前节点值添加至结果列表 $ans$ 中，然后将前驱节点的右子树指向当前节点 `root`，并将当前节点更新为 `root.left`。 - 若前驱节点 `pre` 的右子树不为空，将前驱节点右子树指向空（即解除 `pre` 与 `root` 的指向关系），并将当前节点更新为 `root.right`。
     * Morris 遍历无需使用栈，空间复杂度为 O(1)。核心思想是： 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是二叉树的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0144.Binary%20Tree%20Preorder%20Traversal/README.md
     */
    public static class Method3 {
        public static class Solution {
            public List<Integer> preorderTraversal(TreeNode root) {
                List<Integer> ans = new ArrayList<>();
                while (root != null) {
                    if (root.left == null) {
                        // 样例 1 中，观察本行执行后 ans 的变化（节选）  [1] → [1,2,3]。
                        ans.add(root.val);
                        root = root.right;
                    } else {
                        TreeNode prev = root.left;
                        while (prev.right != null && prev.right != root) {
                            prev = prev.right;
                        }
                        if (prev.right == null) {
                            ans.add(root.val);
                            prev.right = root;
                            root = root.left;
                        } else {
                            prev.right = null;
                            root = root.right;
                        }
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(144, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":144,\"name\":\"preorderTraversal\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,null,2,3]],\"expected\":[1,2,3]},{\"inputs\":[[1,2,3,4,5,null,8,null,null,6,7,9]],\"expected\":[1,2,4,5,6,7,3,8,9]},{\"inputs\":[[]],\"expected\":[]},{\"inputs\":[[1]],\"expected\":[1]}]}";
}
