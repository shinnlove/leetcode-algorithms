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
 * LeetCode 199 · 二叉树的右视图 / Binary Tree Right Side View · Medium
 * 配套笔记  ../LT_0199_二叉树与多叉树_二叉树的右视图.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,null,5,null,4]] → [1,3,4]
 * 自测  右视图按深度选最右节点。即使根有右孩子，更深一层的最右节点仍可能位于左子树。
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #25
 * https://leetcode.cn/problems/binary-tree-right-side-view/
 * BFS、DFS、自底向上合并左右子树视图
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0199.Binary%20Tree%20Right%20Side%20View/README.md
 * 本版依据题面条件独立编写
 */
public class LT0199BinaryTreeRightSideView {
    /**
     * 解法 1 · BFS
     * 从右侧看，每层只看到最右边的节点。 $n≤ 100$。层序时先把右孩子入队，则队头就是该层最右节点，记下后即可扫完本层。不必事后再取每层末尾。 我们可以使用广度优先搜索，定义一个队列 $q$，将根节点放入队列中。每次从队列中取出当前层的所有节点，对于当前节点，我们先判断右子树是否存在，若存在则将右子树放入队列中；再判断左子树是否存在，若存在则将左子树放入队列中。这样每次取出队列中的第一个节点即为该层的右视图节点。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉树节点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0199.Binary%20Tree%20Right%20Side%20View/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<Integer> rightSideView(TreeNode root) {
                // 从右侧看，每层只看到最右边的节点。 n\le 100。层序时先把右孩子入队，则队头就是该层最右节点，记下后即可扫完本层。不必事后再取每层末尾。
                List<Integer> ans = new ArrayList<>();
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return ans;
                }
                Deque<TreeNode> q = new ArrayDeque<>();
                q.offer(root);
                while (!q.isEmpty()) {
                    // 2. 样例 1 中，观察本行执行后 ans 的变化（节选）  [1] → [1,3] → [1,3,4]。
                    ans.add(q.peekFirst().val);
                    // 固定本层节点数量，新入队的节点留到下一层处理。
                    for (int k = q.size(); k > 0; --k) {
                        TreeNode node = q.poll();
                        if (node.right != null) {
                            q.offer(node.right);
                        }
                        if (node.left != null) {
                            q.offer(node.left);
                        }
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · DFS
     * 方法一用队列。先递归右子树再左子树，并带上深度：某深度第一次到达时记下的就是该层最右节点，空间随高度而不是宽度。 使用 DFS 深度优先遍历二叉树，每次先遍历右子树，再遍历左子树，这样每层第一个遍历到的节点即为该层的右视图节点。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉树节点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0199.Binary%20Tree%20Right%20Side%20View/README.md
     */
    public static class Method2 {
        public static class Solution {
            private List<Integer> ans = new ArrayList<>();

            public List<Integer> rightSideView(TreeNode root) {
                // 方法一用队列。先递归右子树再左子树，并带上深度：某深度第一次到达时记下的就是该层最右节点，空间随高度而不是宽度。
                dfs(root, 0);
                return ans;
            }

            private void dfs(TreeNode root, int depth) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return;
                }
                if (ans.size() == depth) {
                    // 2. 样例 1 中，观察本行执行后 ans 的变化（节选）  [1] → [1,3] → [1,3,4]。
                    ans.add(root.val);
                }
                // 3. 跟踪右子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                dfs(root.right, depth + 1);
                dfs(root.left, depth + 1);
            }
        }
    }

    /**
     * 解法 3 · 自底向上合并左右子树视图
     * 每个子树返回一份按相对深度排列的视图。右视图已覆盖的深度全部取右侧，只有左子树超出右子树高度的部分才要追加。
     * 最坏时间 O(nh)，所有活动视图合计 O(n)，另有 O(h) 递归栈。
     * 本版依据题面条件独立编写
     */
    public static class Method3 {
        public static class Solution {
            public List<Integer> rightSideView(TreeNode r){
                // 处理 r 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if(r==null)return new ArrayList<>();
                List<Integer> left=rightSideView(r.left), right=rightSideView(r.right);
                List<Integer> out=new ArrayList<>();out.add(r.val);out.addAll(right);
                for(int i=right.size();i<left.size();i++)out.add(left.get(i));
                return out;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(199, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":199,\"name\":\"rightSideView\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,null,5,null,4]],\"expected\":[1,3,4]},{\"inputs\":[[1,2,3,4,null,null,null,5]],\"expected\":[1,3,4,5]},{\"inputs\":[[1,null,3]],\"expected\":[1,3]},{\"inputs\":[[]],\"expected\":[]}]}";
}
