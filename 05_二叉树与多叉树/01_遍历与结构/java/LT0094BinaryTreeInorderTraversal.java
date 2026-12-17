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
 * LeetCode 94 · 二叉树的中序遍历 / Binary Tree Inorder Traversal · Easy
 * 配套笔记  ../LT_0094_二叉树与多叉树_二叉树的中序遍历.md
 * 中序是左根右，BST 上输出有序。
 * 手算样例 1（参数列表 → 参考结果）  [[1,null,2,3]] → [1,3,2]
 * 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #129
 * https://leetcode.cn/problems/binary-tree-inorder-traversal/
 * 递归遍历、栈实现非递归遍历、Morris 实现中序遍历
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0094.Binary%20Tree%20Inorder%20Traversal/README.md
 */
public class LT0094BinaryTreeInorderTraversal {
    /**
     * 解法 1 · 递归遍历
     * 中序遍历的顺序是「左、根、右」。树本身按递归定义，因此可以直接递归：先走完左子树，再记录根，再走右子树。 $n ≤ 100$，最坏 $O(n)$ 的递归栈可以接受。进阶才要求改成迭代。 我们先递归左子树，再访问根节点，接着递归右子树。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点数，空间复杂度主要取决于递归调用的栈空间。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0094.Binary%20Tree%20Inorder%20Traversal/README.md
     */
    public static class Method1 {
        public static class Solution {
            private List<Integer> ans = new ArrayList<>();

            public List<Integer> inorderTraversal(TreeNode root) {
                dfs(root);
                return ans;
            }

            private void dfs(TreeNode root) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return;
                }
                // 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                dfs(root.left);
                ans.add(root.val);
                // 3. 跟踪右子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                dfs(root.right);
            }
        }
    }

    /**
     * 解法 2 · 栈实现非递归遍历
     * 方法一已经得到正确序列，进阶要去掉系统递归。递归的本质是一路向左，走不动再弹出处理、转向右子树。用显式栈模拟这一过程：有左孩子就压栈下探，否则弹出访问并改走右孩子。顺序与中序相同，空间仍为 $O(n)$。 非递归的思路如下： 1. 定义一个栈 $stk$ 2. 将树的左节点依次入栈 3. 左节点为空时，弹出栈顶元素并处理 4. 重复 2-3 的操作
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点数，空间复杂度主要取决于栈空间。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0094.Binary%20Tree%20Inorder%20Traversal/README.md
     */
    public static class Method2 {
        public static class Solution {
            public List<Integer> inorderTraversal(TreeNode root) {
                List<Integer> ans = new ArrayList<>();
                Deque<TreeNode> stk = new ArrayDeque<>();
                while (root != null || !stk.isEmpty()) {
                    if (root != null) {
                        // 样例 1 中，观察本行执行后 stk 的变化（节选）  [树节点(1)] → [树节点(2)] → [树节点(3),树节点(2)]。
                        stk.push(root);
                        root = root.left;
                    } else {
                        root = stk.pop();
                        ans.add(root.val);
                        root = root.right;
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 3 · Morris 实现中序遍历
     * 方法二仍把空间留在 $O(h)$。若还要 $O(1)$ 额外空间，可以利用 Morris 的观察：左子树中最右结点的后继本来就是当前根，只是右指针空着。临时把这条空指针接到根上，沿左链走下去；回来时再拆掉。树自身的空指针充当栈，中序顺序不变，空间为 $O(1)$。 遍历二叉树节点， 1. 若当前节点 root 的左子树为空，将当前节点值添加至结果列表 ans 中，并将当前节点更新为 `root.right` 2. 若当前节点 root 的左子树不为空，找到左子树的最右节点 prev（也即是 root 节点在中序遍历下的前驱节点）： - 若前驱节点 prev 的右子树为空，将前驱节点的右子树指向当前节点 root，并将当前节点更新为 `root.left`。
     * Morris 遍历无需使用栈，空间复杂度为 O(1)。核心思想是： 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是二叉树的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0094.Binary%20Tree%20Inorder%20Traversal/README.md
     */
    public static class Method3 {
        public static class Solution {
            public List<Integer> inorderTraversal(TreeNode root) {
                List<Integer> ans = new ArrayList<>();
                while (root != null) {
                    if (root.left == null) {
                        // 样例 1 中，观察本行执行后 ans 的变化（节选）  [1] → [1,3]。
                        ans.add(root.val);
                        root = root.right;
                    } else {
                        TreeNode prev = root.left;
                        while (prev.right != null && prev.right != root) {
                            prev = prev.right;
                        }
                        if (prev.right == null) {
                            prev.right = root;
                            root = root.left;
                        } else {
                            ans.add(root.val);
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
        ExampleRunner.run(94, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":94,\"name\":\"inorderTraversal\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,null,2,3]],\"expected\":[1,3,2]},{\"inputs\":[[1,2,3,4,5,null,8,null,null,6,7,9]],\"expected\":[4,2,6,5,7,1,3,9,8]},{\"inputs\":[[]],\"expected\":[]},{\"inputs\":[[1]],\"expected\":[1]}]}";
}
