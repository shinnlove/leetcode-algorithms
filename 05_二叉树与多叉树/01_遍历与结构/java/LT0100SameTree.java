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
 * LeetCode 100 · 相同的树 / Same Tree · Easy
 * 配套笔记  ../LT_0100_二叉树与多叉树_相同的树.md
 * 相同位置递归比较结构和值。
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3],[1,2,3]] → true
 * 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #147
 * https://leetcode.cn/problems/same-tree/
 * DFS、BFS、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0100.Same%20Tree/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/100.%20Same%20Tree
 */
public class LT0100SameTree {
    /**
     * 解法 1 · DFS
     * 两棵树是否相同，取决于对应位置的结构与取值是否一致。若先各自遍历再比较序列，还要额外约定空位编码，实现更绕。节点数不超过 $100$，递归深度可以接受。 树由根与左右子树递归定义，因此只需比较当前一对节点：同为空则相同，仅一方为空或值不同则不同，否则分别递归左右孩子。 我们可以使用 DFS 递归的方法来解决这个问题。 首先判断两个二叉树的根节点是否相同，如果两个根节点都为空，则两个二叉树相同，如果两个根节点中有且只有一个为空，则两个二叉树一定不同。如果两个根节点都不为空，则判断它们的值是否相同，如果不相同则两个二叉树一定不同，如果相同，则分别判断两个二叉树的左子树是否相同以及右子树是否相同。当以上所有条件都满足时，两个二叉树才相同。
     * 时间复杂度 O(min(m, n))，空间复杂度 O(min(m, n))。其中 m 和 n 分别是两个二叉树的节点个数。空间复杂度主要取决于递归调用的层数，递归调用的层数不会超过较小的二叉树的节点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0100.Same%20Tree/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean isSameTree(TreeNode p, TreeNode q) {
                if (p == q) return true;
                // 处理 p 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (p == null || q == null || p.val != q.val) return false;
                return isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
            }
        }
    }

    /**
     * 解法 2 · BFS
     * 方法一已经给出结果，代价是系统递归栈。若改为迭代，需要按相同顺序同步访问两棵树。层序队列可以成对取出节点比较取值与孩子是否存在，再把对应孩子成对入队，不再使用递归。 我们也可以使用 BFS 迭代的方法来解决这个问题。 首先将两个二叉树的根节点分别加入两个队列。每次从两个队列各取出一个节点，进行如下比较操作。如果两个节点的值不相同，则两个二叉树的结构一定不同，如果两个节点的值相同，则判断两个节点的子节点是否为空，如果只有一个节点的左子节点为空，则两个二叉树的结构一定不同，如果只有一个节点的右子节点为空，则两个二叉树的结构一定不同，如果左右子节点的结构相同，则将两个节点的左子节点和右子节点分别加入两个队列，对于下一次迭代，将从两个队列各取出一个节点进行比较。当两个队列同时为空时，说明我们已经比较完了所有节点，两个二叉树的结构完全相同。
     * 时间复杂度 O(min(m, n))，空间复杂度 O(min(m, n))。其中 m 和 n 分别是两个二叉树的节点个数。空间复杂度主要取决于队列中的元素个数，队列中的元素个数不会超过较小的二叉树的节点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0100.Same%20Tree/README.md
     */
    public static class Method2 {
        public static class Solution {
            public boolean isSameTree(TreeNode p, TreeNode q) {
                if (p == q) {
                    return true;
                }
                // 1. 处理 p 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (p == null || q == null) {
                    return false;
                }
                Deque<TreeNode> q1 = new ArrayDeque<>();
                Deque<TreeNode> q2 = new ArrayDeque<>();
                q1.offer(p);
                q2.offer(q);
                while (!q1.isEmpty() && !q2.isEmpty()) {
                    p = q1.poll();
                    // 2. 样例 1 中，观察本行执行后 q 的变化（节选）  树节点(1) → 树节点(2) → 树节点(3)。
                    q = q2.poll();
                    if (p.val != q.val) {
                        return false;
                    }
                    TreeNode la = p.left, ra = p.right;
                    TreeNode lb = q.left, rb = q.right;
                    if ((la != null && lb == null) || (lb != null && la == null)) {
                        return false;
                    }
                    if ((ra != null && rb == null) || (rb != null && ra == null)) {
                        return false;
                    }
                    if (la != null) {
                        q1.offer(la);
                        q2.offer(lb);
                    }
                    if (ra != null) {
                        q1.offer(ra);
                        q2.offer(rb);
                    }
                }
                return true;
            }
        }
    }

    /**
     * 解法 3 · 逐项维护状态
     * 时间 O(n)，空间 O(h)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/100.%20Same%20Tree
     */
    public static class Method3 {
        public static class Solution {
          public boolean isSameTree(TreeNode p, TreeNode q) {
            // 处理 p 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if (p == null || q == null)
              return p == q;
            return p.val == q.val &&          //
                isSameTree(p.left, q.left) && //
                isSameTree(p.right, q.right);
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(100, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":100,\"name\":\"isSameTree\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3],[1,2,3]],\"expected\":true},{\"inputs\":[[1,2],[1,null,2]],\"expected\":false},{\"inputs\":[[1,2,1],[1,1,2]],\"expected\":false}]}";
}
